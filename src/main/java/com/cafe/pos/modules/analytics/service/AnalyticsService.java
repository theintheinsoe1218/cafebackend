package com.cafe.pos.modules.analytics.service;

import com.cafe.pos.modules.analytics.entity.SalesSummaryDaily;
import com.cafe.pos.modules.analytics.repository.SalesSummaryDailyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final SalesSummaryDailyRepository dailyRepository;

    public List<SalesSummaryDaily> getDailySales(Long branchId, LocalDate start, LocalDate end) {
        return dailyRepository.findByBranchIdAndSummaryDateBetween(branchId, start, end);
    }

    // Logic for generating summaries from orders would go here,
    // triggered by scheduled jobs or events.
}
