package com.cafe.pos.modules.menu.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class MenuItemDto {
    private Long id;
    private Long categoryId;
    private String name;
    private String description;
    private String imageUrl;
    private BigDecimal basePrice;
    private boolean isTaxable;
    private boolean isActive;
    private List<MenuItemVariantDto> variants;
}
