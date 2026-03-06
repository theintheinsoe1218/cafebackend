package com.cafe.pos.modules.payment.mapper;

import com.cafe.pos.modules.order.entity.Order;
import com.cafe.pos.modules.order.entity.OrderItem;
import com.cafe.pos.modules.payment.dto.BillSplitDto;
import com.cafe.pos.modules.payment.dto.BillSplitItemDto;
import com.cafe.pos.modules.payment.entity.BillSplit;
import com.cafe.pos.modules.payment.entity.BillSplitItem;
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
public class BillSplitMapperImpl implements BillSplitMapper {

    @Override
    public BillSplitDto toDto(BillSplit entity) {
        if ( entity == null ) {
            return null;
        }

        BillSplitDto billSplitDto = new BillSplitDto();

        billSplitDto.setOrderId( entityOrderId( entity ) );
        billSplitDto.setCreatedAt( entity.getCreatedAt() );
        billSplitDto.setId( entity.getId() );
        billSplitDto.setSplitItems( billSplitItemListToBillSplitItemDtoList( entity.getSplitItems() ) );
        billSplitDto.setSplitType( entity.getSplitType() );
        billSplitDto.setTotalParts( entity.getTotalParts() );

        return billSplitDto;
    }

    @Override
    public BillSplitItemDto toDto(BillSplitItem entity) {
        if ( entity == null ) {
            return null;
        }

        BillSplitItemDto billSplitItemDto = new BillSplitItemDto();

        billSplitItemDto.setOrderItemId( entityOrderItemId( entity ) );
        billSplitItemDto.setAmount( entity.getAmount() );
        billSplitItemDto.setId( entity.getId() );
        billSplitItemDto.setPaid( entity.isPaid() );

        return billSplitItemDto;
    }

    @Override
    public BillSplit toEntity(BillSplitDto dto) {
        if ( dto == null ) {
            return null;
        }

        BillSplit billSplit = new BillSplit();

        billSplit.setCreatedAt( dto.getCreatedAt() );
        billSplit.setId( dto.getId() );
        billSplit.setSplitType( dto.getSplitType() );
        billSplit.setTotalParts( dto.getTotalParts() );

        return billSplit;
    }

    @Override
    public BillSplitItem toEntity(BillSplitItemDto dto) {
        if ( dto == null ) {
            return null;
        }

        BillSplitItem billSplitItem = new BillSplitItem();

        billSplitItem.setAmount( dto.getAmount() );
        billSplitItem.setId( dto.getId() );
        billSplitItem.setPaid( dto.isPaid() );

        return billSplitItem;
    }

    private Long entityOrderId(BillSplit billSplit) {
        if ( billSplit == null ) {
            return null;
        }
        Order order = billSplit.getOrder();
        if ( order == null ) {
            return null;
        }
        Long id = order.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    protected List<BillSplitItemDto> billSplitItemListToBillSplitItemDtoList(List<BillSplitItem> list) {
        if ( list == null ) {
            return null;
        }

        List<BillSplitItemDto> list1 = new ArrayList<BillSplitItemDto>( list.size() );
        for ( BillSplitItem billSplitItem : list ) {
            list1.add( toDto( billSplitItem ) );
        }

        return list1;
    }

    private Long entityOrderItemId(BillSplitItem billSplitItem) {
        if ( billSplitItem == null ) {
            return null;
        }
        OrderItem orderItem = billSplitItem.getOrderItem();
        if ( orderItem == null ) {
            return null;
        }
        Long id = orderItem.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
