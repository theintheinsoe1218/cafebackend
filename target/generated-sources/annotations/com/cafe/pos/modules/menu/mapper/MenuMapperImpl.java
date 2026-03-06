package com.cafe.pos.modules.menu.mapper;

import com.cafe.pos.modules.menu.dto.MenuCategoryDto;
import com.cafe.pos.modules.menu.dto.MenuItemDto;
import com.cafe.pos.modules.menu.dto.MenuItemVariantDto;
import com.cafe.pos.modules.menu.dto.MenuModifierDto;
import com.cafe.pos.modules.menu.dto.MenuModifierGroupDto;
import com.cafe.pos.modules.menu.entity.MenuCategory;
import com.cafe.pos.modules.menu.entity.MenuItem;
import com.cafe.pos.modules.menu.entity.MenuItemVariant;
import com.cafe.pos.modules.menu.entity.MenuModifier;
import com.cafe.pos.modules.menu.entity.MenuModifierGroup;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-06T11:32:26+0630",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 1.4.200.v20221012-0724, environment: Java 17.0.4.1 (Eclipse Adoptium)"
)
@Component
public class MenuMapperImpl implements MenuMapper {

    @Override
    public MenuCategoryDto toDto(MenuCategory entity) {
        if ( entity == null ) {
            return null;
        }

        MenuCategoryDto menuCategoryDto = new MenuCategoryDto();

        menuCategoryDto.setActive( entity.isActive() );
        menuCategoryDto.setDescription( entity.getDescription() );
        menuCategoryDto.setDisplayOrder( entity.getDisplayOrder() );
        menuCategoryDto.setId( entity.getId() );
        menuCategoryDto.setImageUrl( entity.getImageUrl() );
        menuCategoryDto.setItems( menuItemListToMenuItemDtoList( entity.getItems() ) );
        menuCategoryDto.setName( entity.getName() );

        return menuCategoryDto;
    }

    @Override
    public MenuCategory toEntity(MenuCategoryDto dto) {
        if ( dto == null ) {
            return null;
        }

        MenuCategory menuCategory = new MenuCategory();

        menuCategory.setId( dto.getId() );
        menuCategory.setActive( dto.isActive() );
        menuCategory.setDescription( dto.getDescription() );
        menuCategory.setDisplayOrder( dto.getDisplayOrder() );
        menuCategory.setImageUrl( dto.getImageUrl() );
        menuCategory.setName( dto.getName() );

        return menuCategory;
    }

    @Override
    public MenuItemDto toDto(MenuItem entity) {
        if ( entity == null ) {
            return null;
        }

        MenuItemDto menuItemDto = new MenuItemDto();

        menuItemDto.setCategoryId( entityCategoryId( entity ) );
        menuItemDto.setActive( entity.isActive() );
        menuItemDto.setBasePrice( entity.getBasePrice() );
        menuItemDto.setDescription( entity.getDescription() );
        menuItemDto.setId( entity.getId() );
        menuItemDto.setImageUrl( entity.getImageUrl() );
        menuItemDto.setName( entity.getName() );
        menuItemDto.setTaxable( entity.isTaxable() );
        menuItemDto.setVariants( menuItemVariantListToMenuItemVariantDtoList( entity.getVariants() ) );

        return menuItemDto;
    }

    @Override
    public MenuItem toEntity(MenuItemDto dto) {
        if ( dto == null ) {
            return null;
        }

        MenuItem menuItem = new MenuItem();

        menuItem.setId( dto.getId() );
        menuItem.setActive( dto.isActive() );
        menuItem.setBasePrice( dto.getBasePrice() );
        menuItem.setDescription( dto.getDescription() );
        menuItem.setImageUrl( dto.getImageUrl() );
        menuItem.setName( dto.getName() );
        menuItem.setTaxable( dto.isTaxable() );

        return menuItem;
    }

    @Override
    public MenuItemVariantDto toDto(MenuItemVariant entity) {
        if ( entity == null ) {
            return null;
        }

        MenuItemVariantDto menuItemVariantDto = new MenuItemVariantDto();

        menuItemVariantDto.setActive( entity.isActive() );
        menuItemVariantDto.setId( entity.getId() );
        menuItemVariantDto.setName( entity.getName() );
        menuItemVariantDto.setPriceOverride( entity.getPriceOverride() );

        return menuItemVariantDto;
    }

    @Override
    public MenuItemVariant toEntity(MenuItemVariantDto dto) {
        if ( dto == null ) {
            return null;
        }

        MenuItemVariant menuItemVariant = new MenuItemVariant();

        menuItemVariant.setId( dto.getId() );
        menuItemVariant.setActive( dto.isActive() );
        menuItemVariant.setName( dto.getName() );
        menuItemVariant.setPriceOverride( dto.getPriceOverride() );

        return menuItemVariant;
    }

    @Override
    public MenuModifierGroupDto toDto(MenuModifierGroup entity) {
        if ( entity == null ) {
            return null;
        }

        MenuModifierGroupDto menuModifierGroupDto = new MenuModifierGroupDto();

        menuModifierGroupDto.setId( entity.getId() );
        menuModifierGroupDto.setMaxSelection( entity.getMaxSelection() );
        menuModifierGroupDto.setMinSelection( entity.getMinSelection() );
        menuModifierGroupDto.setModifiers( menuModifierListToMenuModifierDtoList( entity.getModifiers() ) );
        menuModifierGroupDto.setName( entity.getName() );

        return menuModifierGroupDto;
    }

    @Override
    public MenuModifierGroup toEntity(MenuModifierGroupDto dto) {
        if ( dto == null ) {
            return null;
        }

        MenuModifierGroup menuModifierGroup = new MenuModifierGroup();

        menuModifierGroup.setId( dto.getId() );
        menuModifierGroup.setMaxSelection( dto.getMaxSelection() );
        menuModifierGroup.setMinSelection( dto.getMinSelection() );
        menuModifierGroup.setModifiers( menuModifierDtoListToMenuModifierList( dto.getModifiers() ) );
        menuModifierGroup.setName( dto.getName() );

        return menuModifierGroup;
    }

    @Override
    public MenuModifierDto toDto(MenuModifier entity) {
        if ( entity == null ) {
            return null;
        }

        MenuModifierDto menuModifierDto = new MenuModifierDto();

        menuModifierDto.setActive( entity.isActive() );
        menuModifierDto.setId( entity.getId() );
        menuModifierDto.setName( entity.getName() );
        menuModifierDto.setPrice( entity.getPrice() );

        return menuModifierDto;
    }

    @Override
    public MenuModifier toEntity(MenuModifierDto dto) {
        if ( dto == null ) {
            return null;
        }

        MenuModifier menuModifier = new MenuModifier();

        menuModifier.setId( dto.getId() );
        menuModifier.setActive( dto.isActive() );
        menuModifier.setName( dto.getName() );
        menuModifier.setPrice( dto.getPrice() );

        return menuModifier;
    }

    protected List<MenuItemDto> menuItemListToMenuItemDtoList(List<MenuItem> list) {
        if ( list == null ) {
            return null;
        }

        List<MenuItemDto> list1 = new ArrayList<MenuItemDto>( list.size() );
        for ( MenuItem menuItem : list ) {
            list1.add( toDto( menuItem ) );
        }

        return list1;
    }

    private Long entityCategoryId(MenuItem menuItem) {
        if ( menuItem == null ) {
            return null;
        }
        MenuCategory category = menuItem.getCategory();
        if ( category == null ) {
            return null;
        }
        Long id = category.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    protected List<MenuItemVariantDto> menuItemVariantListToMenuItemVariantDtoList(List<MenuItemVariant> list) {
        if ( list == null ) {
            return null;
        }

        List<MenuItemVariantDto> list1 = new ArrayList<MenuItemVariantDto>( list.size() );
        for ( MenuItemVariant menuItemVariant : list ) {
            list1.add( toDto( menuItemVariant ) );
        }

        return list1;
    }

    protected List<MenuModifierDto> menuModifierListToMenuModifierDtoList(List<MenuModifier> list) {
        if ( list == null ) {
            return null;
        }

        List<MenuModifierDto> list1 = new ArrayList<MenuModifierDto>( list.size() );
        for ( MenuModifier menuModifier : list ) {
            list1.add( toDto( menuModifier ) );
        }

        return list1;
    }

    protected List<MenuModifier> menuModifierDtoListToMenuModifierList(List<MenuModifierDto> list) {
        if ( list == null ) {
            return null;
        }

        List<MenuModifier> list1 = new ArrayList<MenuModifier>( list.size() );
        for ( MenuModifierDto menuModifierDto : list ) {
            list1.add( toEntity( menuModifierDto ) );
        }

        return list1;
    }
}
