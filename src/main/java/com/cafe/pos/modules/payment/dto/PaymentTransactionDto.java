package com.cafe.pos.modules.payment.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class PaymentTransactionDto {
    private Long id;
    private Long paymentMethodId;
    private BigDecimal amount;
    private String transactionReference;
    private String status;
    private LocalDateTime createdAt;
}
