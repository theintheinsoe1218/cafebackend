package com.cafe.pos.modules.order.controller;

import com.cafe.pos.common.api.ApiResponse;
import com.cafe.pos.modules.order.dto.OrderDto;
import com.cafe.pos.modules.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/branch/{branchId}")
    public ResponseEntity<ApiResponse<List<OrderDto>>> getOrdersByBranch(@PathVariable Long branchId) {
        return ResponseEntity.ok(ApiResponse.success(orderService.getOrdersByBranch(branchId)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<OrderDto>> createOrder(@RequestBody OrderDto orderDto) {
        return ResponseEntity.ok(ApiResponse.success(orderService.createOrder(orderDto), "Order created successfully"));
    }

    @PatchMapping("/{orderId}/status")
    public ResponseEntity<ApiResponse<OrderDto>> updateOrderStatus(
            @PathVariable Long orderId, @RequestParam String status) {
        return ResponseEntity
                .ok(ApiResponse.success(orderService.updateOrderStatus(orderId, status), "Order status updated"));
    }
}
