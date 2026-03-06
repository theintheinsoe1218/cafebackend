package com.cafe.pos.modules.loyalty.repository;

import com.cafe.pos.modules.loyalty.entity.LoyaltyTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LoyaltyTransactionRepository extends JpaRepository<LoyaltyTransaction, Long> {
    List<LoyaltyTransaction> findByCustomerLoyaltyId(Long customerLoyaltyId);
}
