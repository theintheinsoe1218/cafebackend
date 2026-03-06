package com.cafe.pos.modules.inventory.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class IngredientDto {
    private Long id;
    private String name;
    private String unit;
    private BigDecimal minimumStockLevel;
}
