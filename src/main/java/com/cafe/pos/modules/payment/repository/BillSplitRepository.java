package com.cafe.pos.modules.payment.repository;

import com.cafe.pos.modules.payment.entity.BillSplit;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface BillSplitRepository extends JpaRepository<BillSplit, Long> {
    Optional<BillSplit> findByOrderId(Long orderId);
}
