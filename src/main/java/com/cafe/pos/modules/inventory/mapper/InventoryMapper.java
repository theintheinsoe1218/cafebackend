package com.cafe.pos.modules.inventory.mapper;

import com.cafe.pos.modules.inventory.dto.IngredientDto;
import com.cafe.pos.modules.inventory.dto.IngredientStockDto;
import com.cafe.pos.modules.inventory.dto.SupplierDto;
import com.cafe.pos.modules.inventory.entity.Ingredient;
import com.cafe.pos.modules.inventory.entity.IngredientStock;
import com.cafe.pos.modules.inventory.entity.Supplier;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface InventoryMapper {

    IngredientDto toDto(Ingredient entity);

    @Mapping(target = "tenantId", ignore = true)
    Ingredient toEntity(IngredientDto dto);

    SupplierDto toDto(Supplier entity);

    @Mapping(target = "tenantId", ignore = true)
    Supplier toEntity(SupplierDto dto);

    @Mapping(source = "branch.id", target = "branchId")
    @Mapping(source = "ingredient.id", target = "ingredientId")
    @Mapping(source = "ingredient.name", target = "ingredientName")
    IngredientStockDto toDto(IngredientStock entity);

    @Mapping(target = "branch", ignore = true)
    @Mapping(target = "ingredient", ignore = true)
    IngredientStock toEntity(IngredientStockDto dto);
}
