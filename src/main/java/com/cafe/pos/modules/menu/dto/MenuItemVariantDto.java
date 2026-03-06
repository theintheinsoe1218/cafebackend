package com.cafe.pos.modules.menu.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class MenuItemVariantDto {
    private Long id;
    private String name;
    private BigDecimal priceOverride;
    private boolean isActive;
}
