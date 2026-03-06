package com.cafe.pos.modules.kitchen.mapper;

import com.cafe.pos.modules.kitchen.dto.KitchenOrderDto;
import com.cafe.pos.modules.kitchen.dto.KitchenOrderItemDto;
import com.cafe.pos.modules.kitchen.entity.KitchenOrder;
import com.cafe.pos.modules.kitchen.entity.KitchenOrderItem;
import com.cafe.pos.modules.kitchen.entity.KitchenStation;
import com.cafe.pos.modules.menu.entity.MenuItem;
import com.cafe.pos.modules.menu.entity.MenuItemVariant;
import com.cafe.pos.modules.order.entity.Order;
import com.cafe.pos.modules.order.entity.OrderItem;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-06T11:32:24+0630",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 1.4.200.v20221012-0724, environment: Java 17.0.4.1 (Eclipse Adoptium)"
)
@Component
public class KitchenMapperImpl implements KitchenMapper {

    @Override
    public KitchenOrderDto toDto(KitchenOrder entity) {
        if ( entity == null ) {
            return null;
        }

        KitchenOrderDto kitchenOrderDto = new KitchenOrderDto();

        kitchenOrderDto.setOrderId( entityOrderId( entity ) );
        kitchenOrderDto.setStationId( entityStationId( entity ) );
        kitchenOrderDto.setId( entity.getId() );
        kitchenOrderDto.setKitchenItems( kitchenOrderItemListToKitchenOrderItemDtoList( entity.getKitchenItems() ) );
        kitchenOrderDto.setStatus( entity.getStatus() );

        return kitchenOrderDto;
    }

    @Override
    public KitchenOrderItemDto toDto(KitchenOrderItem entity) {
        if ( entity == null ) {
            return null;
        }

        KitchenOrderItemDto kitchenOrderItemDto = new KitchenOrderItemDto();

        kitchenOrderItemDto.setOrderItemId( entityOrderItemId( entity ) );
        kitchenOrderItemDto.setItemName( entityOrderItemMenuItemName( entity ) );
        kitchenOrderItemDto.setVariantName( entityOrderItemVariantName( entity ) );
        kitchenOrderItemDto.setQuantity( entityOrderItemQuantity( entity ) );
        kitchenOrderItemDto.setId( entity.getId() );

        return kitchenOrderItemDto;
    }

    @Override
    public KitchenOrder toEntity(KitchenOrderDto dto) {
        if ( dto == null ) {
            return null;
        }

        KitchenOrder kitchenOrder = new KitchenOrder();

        kitchenOrder.setId( dto.getId() );
        kitchenOrder.setStatus( dto.getStatus() );

        return kitchenOrder;
    }

    private Long entityOrderId(KitchenOrder kitchenOrder) {
        if ( kitchenOrder == null ) {
            return null;
        }
        Order order = kitchenOrder.getOrder();
        if ( order == null ) {
            return null;
        }
        Long id = order.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long entityStationId(KitchenOrder kitchenOrder) {
        if ( kitchenOrder == null ) {
            return null;
        }
        KitchenStation station = kitchenOrder.getStation();
        if ( station == null ) {
            return null;
        }
        Long id = station.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    protected List<KitchenOrderItemDto> kitchenOrderItemListToKitchenOrderItemDtoList(List<KitchenOrderItem> list) {
        if ( list == null ) {
            return null;
        }

        List<KitchenOrderItemDto> list1 = new ArrayList<KitchenOrderItemDto>( list.size() );
        for ( KitchenOrderItem kitchenOrderItem : list ) {
            list1.add( toDto( kitchenOrderItem ) );
        }

        return list1;
    }

    private Long entityOrderItemId(KitchenOrderItem kitchenOrderItem) {
        if ( kitchenOrderItem == null ) {
            return null;
        }
        OrderItem orderItem = kitchenOrderItem.getOrderItem();
        if ( orderItem == null ) {
            return null;
        }
        Long id = orderItem.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityOrderItemMenuItemName(KitchenOrderItem kitchenOrderItem) {
        if ( kitchenOrderItem == null ) {
            return null;
        }
        OrderItem orderItem = kitchenOrderItem.getOrderItem();
        if ( orderItem == null ) {
            return null;
        }
        MenuItem menuItem = orderItem.getMenuItem();
        if ( menuItem == null ) {
            return null;
        }
        String name = menuItem.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }

    private String entityOrderItemVariantName(KitchenOrderItem kitchenOrderItem) {
        if ( kitchenOrderItem == null ) {
            return null;
        }
        OrderItem orderItem = kitchenOrderItem.getOrderItem();
        if ( orderItem == null ) {
            return null;
        }
        MenuItemVariant variant = orderItem.getVariant();
        if ( variant == null ) {
            return null;
        }
        String name = variant.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }

    private int entityOrderItemQuantity(KitchenOrderItem kitchenOrderItem) {
        if ( kitchenOrderItem == null ) {
            return 0;
        }
        OrderItem orderItem = kitchenOrderItem.getOrderItem();
        if ( orderItem == null ) {
            return 0;
        }
        int quantity = orderItem.getQuantity();
        return quantity;
    }
}
