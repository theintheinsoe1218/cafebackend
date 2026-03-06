package com.cafe.pos.modules.analytics.repository;

import com.cafe.pos.modules.analytics.entity.SalesSummaryDaily;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface SalesSummaryDailyRepository extends JpaRepository<SalesSummaryDaily, Long> {
    List<SalesSummaryDaily> findByBranchIdAndSummaryDateBetween(Long branchId, LocalDate start, LocalDate end);
}
