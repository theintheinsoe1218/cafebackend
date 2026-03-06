package com.cafe.pos.modules.menu.mapper;

import com.cafe.pos.modules.menu.dto.*;
import com.cafe.pos.modules.menu.entity.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MenuMapper {

    MenuCategoryDto toDto(MenuCategory entity);

    @Mapping(target = "tenantId", ignore = true)
    @Mapping(target = "items", ignore = true)
    MenuCategory toEntity(MenuCategoryDto dto);

    @Mapping(source = "category.id", target = "categoryId")
    MenuItemDto toDto(MenuItem entity);

    @Mapping(target = "category", ignore = true)
    @Mapping(target = "tenantId", ignore = true)
    @Mapping(target = "variants", ignore = true)
    MenuItem toEntity(MenuItemDto dto);

    MenuItemVariantDto toDto(MenuItemVariant entity);

    MenuItemVariant toEntity(MenuItemVariantDto dto);

    MenuModifierGroupDto toDto(MenuModifierGroup entity);

    MenuModifierGroup toEntity(MenuModifierGroupDto dto);

    MenuModifierDto toDto(MenuModifier entity);

    MenuModifier toEntity(MenuModifierDto dto);
}
