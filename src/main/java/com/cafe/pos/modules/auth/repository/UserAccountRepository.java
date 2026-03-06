package com.cafe.pos.modules.auth.repository;

import com.cafe.pos.modules.auth.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
    Optional<UserAccount> findByUsername(String username);

    Optional<UserAccount> findByTenantIdAndUsername(String tenantId, String username);
}
