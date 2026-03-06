package com.cafe.pos.modules.inventory.mapper;

import com.cafe.pos.modules.auth.entity.Branch;
import com.cafe.pos.modules.inventory.dto.IngredientDto;
import com.cafe.pos.modules.inventory.dto.IngredientStockDto;
import com.cafe.pos.modules.inventory.dto.SupplierDto;
import com.cafe.pos.modules.inventory.entity.Ingredient;
import com.cafe.pos.modules.inventory.entity.IngredientStock;
import com.cafe.pos.modules.inventory.entity.Supplier;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-06T11:32:26+0630",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 1.4.200.v20221012-0724, environment: Java 17.0.4.1 (Eclipse Adoptium)"
)
@Component
public class InventoryMapperImpl implements InventoryMapper {

    @Override
    public IngredientDto toDto(Ingredient entity) {
        if ( entity == null ) {
            return null;
        }

        IngredientDto ingredientDto = new IngredientDto();

        ingredientDto.setId( entity.getId() );
        ingredientDto.setMinimumStockLevel( entity.getMinimumStockLevel() );
        ingredientDto.setName( entity.getName() );
        ingredientDto.setUnit( entity.getUnit() );

        return ingredientDto;
    }

    @Override
    public Ingredient toEntity(IngredientDto dto) {
        if ( dto == null ) {
            return null;
        }

        Ingredient ingredient = new Ingredient();

        ingredient.setId( dto.getId() );
        ingredient.setMinimumStockLevel( dto.getMinimumStockLevel() );
        ingredient.setName( dto.getName() );
        ingredient.setUnit( dto.getUnit() );

        return ingredient;
    }

    @Override
    public SupplierDto toDto(Supplier entity) {
        if ( entity == null ) {
            return null;
        }

        SupplierDto supplierDto = new SupplierDto();

        supplierDto.setAddress( entity.getAddress() );
        supplierDto.setContactName( entity.getContactName() );
        supplierDto.setEmail( entity.getEmail() );
        supplierDto.setId( entity.getId() );
        supplierDto.setName( entity.getName() );
        supplierDto.setPhone( entity.getPhone() );

        return supplierDto;
    }

    @Override
    public Supplier toEntity(SupplierDto dto) {
        if ( dto == null ) {
            return null;
        }

        Supplier supplier = new Supplier();

        supplier.setId( dto.getId() );
        supplier.setAddress( dto.getAddress() );
        supplier.setContactName( dto.getContactName() );
        supplier.setEmail( dto.getEmail() );
        supplier.setName( dto.getName() );
        supplier.setPhone( dto.getPhone() );

        return supplier;
    }

    @Override
    public IngredientStockDto toDto(IngredientStock entity) {
        if ( entity == null ) {
            return null;
        }

        IngredientStockDto ingredientStockDto = new IngredientStockDto();

        ingredientStockDto.setBranchId( entityBranchId( entity ) );
        ingredientStockDto.setIngredientId( entityIngredientId( entity ) );
        ingredientStockDto.setIngredientName( entityIngredientName( entity ) );
        ingredientStockDto.setAvailableQuantity( entity.getAvailableQuantity() );
        ingredientStockDto.setId( entity.getId() );
        ingredientStockDto.setUpdatedAt( entity.getUpdatedAt() );

        return ingredientStockDto;
    }

    @Override
    public IngredientStock toEntity(IngredientStockDto dto) {
        if ( dto == null ) {
            return null;
        }

        IngredientStock ingredientStock = new IngredientStock();

        ingredientStock.setAvailableQuantity( dto.getAvailableQuantity() );
        ingredientStock.setId( dto.getId() );
        ingredientStock.setUpdatedAt( dto.getUpdatedAt() );

        return ingredientStock;
    }

    private Long entityBranchId(IngredientStock ingredientStock) {
        if ( ingredientStock == null ) {
            return null;
        }
        Branch branch = ingredientStock.getBranch();
        if ( branch == null ) {
            return null;
        }
        Long id = branch.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long entityIngredientId(IngredientStock ingredientStock) {
        if ( ingredientStock == null ) {
            return null;
        }
        Ingredient ingredient = ingredientStock.getIngredient();
        if ( ingredient == null ) {
            return null;
        }
        Long id = ingredient.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityIngredientName(IngredientStock ingredientStock) {
        if ( ingredientStock == null ) {
            return null;
        }
        Ingredient ingredient = ingredientStock.getIngredient();
        if ( ingredient == null ) {
            return null;
        }
        String name = ingredient.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }
}
