package com.cafe.pos.modules.loyalty.controller;

import com.cafe.pos.common.api.ApiResponse;
import com.cafe.pos.modules.loyalty.dto.CustomerDto;
import com.cafe.pos.modules.loyalty.service.LoyaltyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loyalty")
@RequiredArgsConstructor
public class LoyaltyController {

    private final LoyaltyService loyaltyService;

    @GetMapping("/customers/search")
    public ResponseEntity<ApiResponse<List<CustomerDto>>> search(@RequestParam String query) {
        return ResponseEntity.ok(ApiResponse.success(loyaltyService.searchCustomers(query)));
    }

    @PostMapping("/customers")
    public ResponseEntity<ApiResponse<CustomerDto>> register(@RequestBody CustomerDto dto) {
        return ResponseEntity.ok(ApiResponse.success(loyaltyService.registerCustomer(dto), "Customer registered"));
    }
}
