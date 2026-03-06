package com.cafe.pos.modules.analytics.controller;

import com.cafe.pos.common.api.ApiResponse;
import com.cafe.pos.modules.analytics.entity.SalesSummaryDaily;
import com.cafe.pos.modules.analytics.service.AnalyticsService;
import com.cafe.pos.modules.analytics.service.AiService;
import com.cafe.pos.modules.analytics.entity.AiInventoryPrediction;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
public class AnalyticsController {

    private final AnalyticsService analyticsService;
    private final AiService aiService;

    @GetMapping("/sales/daily")
    public ResponseEntity<ApiResponse<List<SalesSummaryDaily>>> getDailySales(
            @RequestParam Long branchId,
            @RequestParam String startDate,
            @RequestParam String endDate) {
        return ResponseEntity.ok(ApiResponse.success(analyticsService.getDailySales(
                branchId, LocalDate.parse(startDate), LocalDate.parse(endDate))));
    }

    @GetMapping("/ai/inventory/prediction/{ingredientId}")
    public ResponseEntity<ApiResponse<List<AiInventoryPrediction>>> getPredictions(@PathVariable Long ingredientId) {
        return ResponseEntity.ok(ApiResponse.success(aiService.getInventoryPredictions(ingredientId)));
    }
}
