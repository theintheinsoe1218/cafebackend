package com.cafe.pos.modules.inventory.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class IngredientStockDto {
    private Long id;
    private Long branchId;
    private Long ingredientId;
    private String ingredientName;
    private BigDecimal availableQuantity;
    private LocalDateTime updatedAt;
}
