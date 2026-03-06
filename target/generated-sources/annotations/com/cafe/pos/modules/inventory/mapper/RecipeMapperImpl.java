package com.cafe.pos.modules.inventory.mapper;

import com.cafe.pos.modules.inventory.dto.RecipeDto;
import com.cafe.pos.modules.inventory.dto.RecipeItemDto;
import com.cafe.pos.modules.inventory.entity.Ingredient;
import com.cafe.pos.modules.inventory.entity.Recipe;
import com.cafe.pos.modules.inventory.entity.RecipeItem;
import com.cafe.pos.modules.menu.entity.MenuItem;
import com.cafe.pos.modules.menu.entity.MenuItemVariant;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-06T11:32:25+0630",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 1.4.200.v20221012-0724, environment: Java 17.0.4.1 (Eclipse Adoptium)"
)
@Component
public class RecipeMapperImpl implements RecipeMapper {

    @Override
    public RecipeDto toDto(Recipe entity) {
        if ( entity == null ) {
            return null;
        }

        RecipeDto recipeDto = new RecipeDto();

        recipeDto.setMenuItemId( entityMenuItemId( entity ) );
        recipeDto.setVariantId( entityVariantId( entity ) );
        recipeDto.setId( entity.getId() );
        recipeDto.setRecipeItems( recipeItemListToRecipeItemDtoList( entity.getRecipeItems() ) );

        return recipeDto;
    }

    @Override
    public RecipeItemDto toDto(RecipeItem entity) {
        if ( entity == null ) {
            return null;
        }

        RecipeItemDto recipeItemDto = new RecipeItemDto();

        recipeItemDto.setIngredientId( entityIngredientId( entity ) );
        recipeItemDto.setIngredientName( entityIngredientName( entity ) );
        recipeItemDto.setId( entity.getId() );
        recipeItemDto.setQuantity( entity.getQuantity() );

        return recipeItemDto;
    }

    @Override
    public Recipe toEntity(RecipeDto dto) {
        if ( dto == null ) {
            return null;
        }

        Recipe recipe = new Recipe();

        recipe.setId( dto.getId() );

        return recipe;
    }

    @Override
    public RecipeItem toEntity(RecipeItemDto dto) {
        if ( dto == null ) {
            return null;
        }

        RecipeItem recipeItem = new RecipeItem();

        recipeItem.setId( dto.getId() );
        recipeItem.setQuantity( dto.getQuantity() );

        return recipeItem;
    }

    private Long entityMenuItemId(Recipe recipe) {
        if ( recipe == null ) {
            return null;
        }
        MenuItem menuItem = recipe.getMenuItem();
        if ( menuItem == null ) {
            return null;
        }
        Long id = menuItem.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long entityVariantId(Recipe recipe) {
        if ( recipe == null ) {
            return null;
        }
        MenuItemVariant variant = recipe.getVariant();
        if ( variant == null ) {
            return null;
        }
        Long id = variant.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    protected List<RecipeItemDto> recipeItemListToRecipeItemDtoList(List<RecipeItem> list) {
        if ( list == null ) {
            return null;
        }

        List<RecipeItemDto> list1 = new ArrayList<RecipeItemDto>( list.size() );
        for ( RecipeItem recipeItem : list ) {
            list1.add( toDto( recipeItem ) );
        }

        return list1;
    }

    private Long entityIngredientId(RecipeItem recipeItem) {
        if ( recipeItem == null ) {
            return null;
        }
        Ingredient ingredient = recipeItem.getIngredient();
        if ( ingredient == null ) {
            return null;
        }
        Long id = ingredient.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityIngredientName(RecipeItem recipeItem) {
        if ( recipeItem == null ) {
            return null;
        }
        Ingredient ingredient = recipeItem.getIngredient();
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
