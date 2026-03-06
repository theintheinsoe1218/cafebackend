package com.cafe.pos.modules.payment.controller;

import com.cafe.pos.common.api.ApiResponse;
import com.cafe.pos.modules.payment.dto.*;
import com.cafe.pos.modules.payment.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @GetMapping("/methods")
    public ResponseEntity<ApiResponse<List<PaymentMethodDto>>> getMethods() {
        return ResponseEntity.ok(ApiResponse.success(paymentService.getActivePaymentMethods()));
    }

    @PostMapping("/order/{orderId}")
    public ResponseEntity<ApiResponse<PaymentDto>> payOrder(
            @PathVariable Long orderId, @RequestBody List<PaymentTransactionDto> transactions) {
        return ResponseEntity
                .ok(ApiResponse.success(paymentService.processPayment(orderId, transactions), "Payment processed"));
    }

    @PostMapping("/split")
    public ResponseEntity<ApiResponse<BillSplitDto>> createSplit(@RequestBody BillSplitDto splitDto) {
        return ResponseEntity.ok(ApiResponse.success(paymentService.createBillSplit(splitDto), "Bill split created"));
    }
}
