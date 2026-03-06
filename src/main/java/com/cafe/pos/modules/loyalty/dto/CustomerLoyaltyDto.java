package com.cafe.pos.modules.loyalty.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class CustomerLoyaltyDto {
    private Long id;
    private Long customerId;
    private Long loyaltyProgramId;
    private BigDecimal pointsBalance;
}
