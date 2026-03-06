package com.cafe.pos.modules.inventory.dto;

import lombok.Data;
import java.util.List;

@Data
public class RecipeDto {
    private Long id;
    private Long menuItemId;
    private Long variantId;
    private List<RecipeItemDto> recipeItems;
}
