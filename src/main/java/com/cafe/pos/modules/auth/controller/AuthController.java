package com.cafe.pos.modules.auth.controller;

import com.cafe.pos.common.api.ApiResponse;
import com.cafe.pos.core.security.JwtUtils;
import com.cafe.pos.core.tenant.TenantContext;
import com.cafe.pos.modules.auth.dto.LoginRequest;
import com.cafe.pos.modules.auth.dto.LoginResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> authenticateUser(@RequestBody LoginRequest loginRequest) {
        // Set tenant context for login process (e.g., for UserDetailsService)
        TenantContext.setCurrentTenant(loginRequest.getTenantId());

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);

        User userDetails = (User) authentication.getPrincipal();
        String jwt = jwtUtils.generateJwtToken(userDetails, loginRequest.getTenantId());

        List<String> roles = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());

        LoginResponse response = LoginResponse.builder()
                .token(jwt)
                .username(userDetails.getUsername())
                .roles(roles)
                .tenantId(loginRequest.getTenantId())
                .build();

        return ResponseEntity.ok(ApiResponse.success(response, "Login successful"));
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logoutUser() {
        SecurityContextHolder.clearContext();
        TenantContext.clear();
        return ResponseEntity.ok(ApiResponse.success(null, "Logout successful"));
    }
}
