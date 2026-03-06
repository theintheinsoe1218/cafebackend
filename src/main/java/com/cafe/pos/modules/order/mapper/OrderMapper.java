package com.cafe.pos.modules.order.mapper;

import com.cafe.pos.modules.order.dto.OrderDto;
import com.cafe.pos.modules.order.dto.OrderItemDto;
import com.cafe.pos.modules.order.entity.Order;
import com.cafe.pos.modules.order.entity.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(source = "branch.id", target = "branchId")
    @Mapping(source = "table.id", target = "tableId")
    OrderDto toDto(Order entity);

    @Mapping(target = "branch", ignore = true)
    @Mapping(target = "table", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "tenantId", ignore = true)
    @Mapping(target = "items", ignore = true)
    Order toEntity(OrderDto dto);

    @Mapping(source = "menuItem.id", target = "menuItemId")
    @Mapping(source = "variant.id", target = "variantId")
    OrderItemDto toDto(OrderItem entity);

    @Mapping(target = "order", ignore = true)
    @Mapping(target = "menuItem", ignore = true)
    @Mapping(target = "variant", ignore = true)
    @Mapping(target = "modifiers", ignore = true)
    OrderItem toEntity(OrderItemDto dto);
}
