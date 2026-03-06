package com.cafe.pos.modules.analytics.repository;

import com.cafe.pos.modules.analytics.entity.SalesSummaryMonthly;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SalesSummaryMonthlyRepository extends JpaRepository<SalesSummaryMonthly, Long> {
    List<SalesSummaryMonthly> findByBranchIdAndSummaryYear(Long branchId, Integer year);
}
