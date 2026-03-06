package com.cafe.pos.modules.payment.dto;

import lombok.Data;

@Data
public class PaymentMethodDto {
    private Long id;
    private String name;
    private boolean isActive;
}
