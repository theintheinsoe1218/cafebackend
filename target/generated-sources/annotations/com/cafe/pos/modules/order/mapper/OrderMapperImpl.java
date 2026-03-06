package com.cafe.pos.modules.order.mapper;

import com.cafe.pos.modules.auth.entity.Branch;
import com.cafe.pos.modules.menu.entity.MenuItem;
import com.cafe.pos.modules.menu.entity.MenuItemVariant;
import com.cafe.pos.modules.order.dto.OrderDto;
import com.cafe.pos.modules.order.dto.OrderItemDto;
import com.cafe.pos.modules.order.entity.Order;
import com.cafe.pos.modules.order.entity.OrderItem;
import com.cafe.pos.modules.table.entity.CafeTable;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-06T11:32:27+0630",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 1.4.200.v20221012-0724, environment: Java 17.0.4.1 (Eclipse Adoptium)"
)
@Component
public class OrderMapperImpl implements OrderMapper {

    @Override
    public OrderDto toDto(Order entity) {
        if ( entity == null ) {
            return null;
        }

        OrderDto orderDto = new OrderDto();

        orderDto.setBranchId( entityBranchId( entity ) );
        orderDto.setTableId( entityTableId( entity ) );
        orderDto.setDiscountAmount( entity.getDiscountAmount() );
        orderDto.setId( entity.getId() );
        orderDto.setItems( orderItemListToOrderItemDtoList( entity.getItems() ) );
        orderDto.setOrderType( entity.getOrderType() );
        orderDto.setPaid( entity.isPaid() );
        orderDto.setPayableAmount( entity.getPayableAmount() );
        orderDto.setStatus( entity.getStatus() );
        orderDto.setTaxAmount( entity.getTaxAmount() );
        orderDto.setTotalAmount( entity.getTotalAmount() );

        return orderDto;
    }

    @Override
    public Order toEntity(OrderDto dto) {
        if ( dto == null ) {
            return null;
        }

        Order order = new Order();

        order.setId( dto.getId() );
        order.setDiscountAmount( dto.getDiscountAmount() );
        order.setOrderType( dto.getOrderType() );
        order.setPaid( dto.isPaid() );
        order.setPayableAmount( dto.getPayableAmount() );
        order.setStatus( dto.getStatus() );
        order.setTaxAmount( dto.getTaxAmount() );
        order.setTotalAmount( dto.getTotalAmount() );

        return order;
    }

    @Override
    public OrderItemDto toDto(OrderItem entity) {
        if ( entity == null ) {
            return null;
        }

        OrderItemDto orderItemDto = new OrderItemDto();

        orderItemDto.setMenuItemId( entityMenuItemId( entity ) );
        orderItemDto.setVariantId( entityVariantId( entity ) );
        orderItemDto.setId( entity.getId() );
        orderItemDto.setNotes( entity.getNotes() );
        orderItemDto.setQuantity( entity.getQuantity() );
        orderItemDto.setStatus( entity.getStatus() );
        orderItemDto.setSubTotal( entity.getSubTotal() );
        orderItemDto.setUnitPrice( entity.getUnitPrice() );

        return orderItemDto;
    }

    @Override
    public OrderItem toEntity(OrderItemDto dto) {
        if ( dto == null ) {
            return null;
        }

        OrderItem orderItem = new OrderItem();

        orderItem.setId( dto.getId() );
        orderItem.setNotes( dto.getNotes() );
        orderItem.setQuantity( dto.getQuantity() );
        orderItem.setStatus( dto.getStatus() );
        orderItem.setSubTotal( dto.getSubTotal() );
        orderItem.setUnitPrice( dto.getUnitPrice() );

        return orderItem;
    }

    private Long entityBranchId(Order order) {
        if ( order == null ) {
            return null;
        }
        Branch branch = order.getBranch();
        if ( branch == null ) {
            return null;
        }
        Long id = branch.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long entityTableId(Order order) {
        if ( order == null ) {
            return null;
        }
        CafeTable table = order.getTable();
        if ( table == null ) {
            return null;
        }
        Long id = table.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    protected List<OrderItemDto> orderItemListToOrderItemDtoList(List<OrderItem> list) {
        if ( list == null ) {
            return null;
        }

        List<OrderItemDto> list1 = new ArrayList<OrderItemDto>( list.size() );
        for ( OrderItem orderItem : list ) {
            list1.add( toDto( orderItem ) );
        }

        return list1;
    }

    private Long entityMenuItemId(OrderItem orderItem) {
        if ( orderItem == null ) {
            return null;
        }
        MenuItem menuItem = orderItem.getMenuItem();
        if ( menuItem == null ) {
            return null;
        }
        Long id = menuItem.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long entityVariantId(OrderItem orderItem) {
        if ( orderItem == null ) {
            return null;
        }
        MenuItemVariant variant = orderItem.getVariant();
        if ( variant == null ) {
            return null;
        }
        Long id = variant.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
