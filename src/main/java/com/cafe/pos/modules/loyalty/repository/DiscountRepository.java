package com.cafe.pos.modules.loyalty.repository;

import com.cafe.pos.modules.loyalty.entity.Discount;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface DiscountRepository extends JpaRepository<Discount, Long> {
    List<Discount> findByIsActiveTrueAndValidFromBeforeAndValidUntilAfter(
            LocalDateTime now1, LocalDateTime now2);
}
