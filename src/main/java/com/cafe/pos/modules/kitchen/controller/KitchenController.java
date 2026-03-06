package com.cafe.pos.modules.kitchen.controller;

import com.cafe.pos.common.api.ApiResponse;
import com.cafe.pos.modules.kitchen.dto.KitchenOrderDto;
import com.cafe.pos.modules.kitchen.service.KitchenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/kitchen")
@RequiredArgsConstructor
public class KitchenController {

    private final KitchenService kitchenService;

    @GetMapping("/pending/{stationId}")
    public ResponseEntity<ApiResponse<List<KitchenOrderDto>>> getPendingOrders(@PathVariable Long stationId) {
        return ResponseEntity.ok(ApiResponse.success(kitchenService.getPendingOrdersByStation(stationId)));
    }

    @PatchMapping("/order/{kitchenOrderId}/status")
    public ResponseEntity<ApiResponse<KitchenOrderDto>> updateStatus(
            @PathVariable Long kitchenOrderId, @RequestParam String status) {
        return ResponseEntity.ok(
                ApiResponse.success(kitchenService.updateKitchenOrderStatus(kitchenOrderId, status), "Status updated"));
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<KitchenOrderDto>>> getActiveOrders() {
        return ResponseEntity.ok(ApiResponse.success(kitchenService.getActiveKitchenOrders()));
    }
}
