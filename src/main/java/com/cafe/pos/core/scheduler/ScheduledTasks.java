package com.cafe.pos.core.scheduler;

import com.cafe.pos.modules.analytics.entity.SalesSummaryDaily;
import com.cafe.pos.modules.analytics.repository.SalesSummaryDailyRepository;
import com.cafe.pos.modules.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
@Slf4j
public class ScheduledTasks {

    private final SalesSummaryDailyRepository dailyRepository;
    private final OrderRepository orderRepository;

    // Runs every day at 00:01 AM
    @Scheduled(cron = "0 1 0 * * *")
    @Transactional
    public void aggregateDailySales() {
        log.info("Starting daily sales aggregation...");
        LocalDate yesterday = LocalDate.now().minusDays(1);

        // In a real system, we'd loop through all branches
        // Simplified logic for demonstration
        SalesSummaryDaily summary = new SalesSummaryDaily();
        summary.setSummaryDate(yesterday);
        // summary.setTotalSales(orderRepository.calculateTotalSalesForDate(yesterday));

        dailyRepository.save(summary);
        log.info("Daily sales aggregation completed for {}", yesterday);
    }

    // Runs every hour
    @Scheduled(fixedRate = 3600000)
    public void inventoryCheck() {
        log.info("Performing hourly inventory check...");
        // Logic to check stock levels and send notifications
    }
}
