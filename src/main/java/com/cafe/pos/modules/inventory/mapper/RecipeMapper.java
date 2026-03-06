package com.cafe.pos.modules.inventory.mapper;

import com.cafe.pos.modules.inventory.dto.RecipeDto;
import com.cafe.pos.modules.inventory.dto.RecipeItemDto;
import com.cafe.pos.modules.inventory.entity.Recipe;
import com.cafe.pos.modules.inventory.entity.RecipeItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RecipeMapper {

    @Mapping(source = "menuItem.id", target = "menuItemId")
    @Mapping(source = "variant.id", target = "variantId")
    RecipeDto toDto(Recipe entity);

    @Mapping(source = "ingredient.id", target = "ingredientId")
    @Mapping(source = "ingredient.name", target = "ingredientName")
    RecipeItemDto toDto(RecipeItem entity);

    @Mapping(target = "menuItem", ignore = true)
    @Mapping(target = "variant", ignore = true)
    @Mapping(target = "recipeItems", ignore = true)
    Recipe toEntity(RecipeDto dto);

    @Mapping(target = "recipe", ignore = true)
    @Mapping(target = "ingredient", ignore = true)
    RecipeItem toEntity(RecipeItemDto dto);
}
