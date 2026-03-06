package com.cafe.pos.modules.payment.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class PaymentDto {
    private Long id;
    private Long orderId;
    private BigDecimal totalAmount;
    private String paymentStatus;
    private LocalDateTime createdAt;
    private List<PaymentTransactionDto> transactions;
}
