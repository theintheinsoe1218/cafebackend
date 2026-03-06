package com.cafe.pos.modules.loyalty.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class LoyaltyProgramDto {
    private Long id;
    private String name;
    private String description;
    private BigDecimal pointsPerCurrency;
    private BigDecimal currencyPerPoint;
    private boolean isActive;
}
