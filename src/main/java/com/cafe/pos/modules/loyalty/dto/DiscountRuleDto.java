package com.cafe.pos.modules.loyalty.dto;

import lombok.Data;

@Data
public class DiscountRuleDto {
    private Long id;
    private String ruleType;
    private String ruleValue;
}
