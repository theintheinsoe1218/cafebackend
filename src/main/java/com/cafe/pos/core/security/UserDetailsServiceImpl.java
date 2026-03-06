package com.cafe.pos.core.security;

import com.cafe.pos.core.tenant.TenantContext;
import com.cafe.pos.modules.auth.entity.UserAccount;
import com.cafe.pos.modules.auth.repository.UserAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserAccountRepository userAccountRepository;

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // In a multi-tenant system, we usually need the tenantId too.
        // For JWT login, we might extract it from header or just search across all if
        // username is unique enough (not recommended).
        // For now, we search in the current tenant context.
        String tenantId = TenantContext.getCurrentTenant();

        UserAccount userAccount = userAccountRepository.findByTenantIdAndUsername(tenantId, username)
                .orElseThrow(() -> new UsernameNotFoundException("User Not Found with username: " + username));

        return new User(
                userAccount.getUsername(),
                userAccount.getPassword(),
                userAccount.isActive(),
                true, true, true,
                userAccount.getRoles().stream()
                        .flatMap(role -> role.getPermissions().stream())
                        .map(permission -> new SimpleGrantedAuthority(permission.getName()))
                        .collect(Collectors.toSet()));
    }
}
