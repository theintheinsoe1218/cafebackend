package com.cafe.pos.modules.inventory.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class RecipeItemDto {
    private Long id;
    private Long ingredientId;
    private String ingredientName;
    private BigDecimal quantity;
}
