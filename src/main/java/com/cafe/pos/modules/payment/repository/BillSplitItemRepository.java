package com.cafe.pos.modules.payment.repository;

import com.cafe.pos.modules.payment.entity.BillSplitItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillSplitItemRepository extends JpaRepository<BillSplitItem, Long> {
}
