package com.cafe.pos.modules.loyalty.repository;

import com.cafe.pos.modules.loyalty.entity.DiscountRule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DiscountRuleRepository extends JpaRepository<DiscountRule, Long> {
}
