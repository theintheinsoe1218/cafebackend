package com.cafe.pos.modules.kitchen.mapper;

import com.cafe.pos.modules.kitchen.dto.KitchenOrderDto;
import com.cafe.pos.modules.kitchen.dto.KitchenOrderItemDto;
import com.cafe.pos.modules.kitchen.entity.KitchenOrder;
import com.cafe.pos.modules.kitchen.entity.KitchenOrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface KitchenMapper {

    @Mapping(source = "order.id", target = "orderId")
    @Mapping(source = "station.id", target = "stationId")
    KitchenOrderDto toDto(KitchenOrder entity);

    @Mapping(source = "orderItem.id", target = "orderItemId")
    @Mapping(source = "orderItem.menuItem.name", target = "itemName")
    @Mapping(source = "orderItem.variant.name", target = "variantName")
    @Mapping(source = "orderItem.quantity", target = "quantity")
    KitchenOrderItemDto toDto(KitchenOrderItem entity);

    @Mapping(target = "order", ignore = true)
    @Mapping(target = "station", ignore = true)
    @Mapping(target = "kitchenItems", ignore = true)
    KitchenOrder toEntity(KitchenOrderDto dto);
}
