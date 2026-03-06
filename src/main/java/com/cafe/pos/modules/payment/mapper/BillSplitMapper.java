package com.cafe.pos.modules.payment.mapper;

import com.cafe.pos.modules.payment.dto.BillSplitDto;
import com.cafe.pos.modules.payment.dto.BillSplitItemDto;
import com.cafe.pos.modules.payment.entity.BillSplit;
import com.cafe.pos.modules.payment.entity.BillSplitItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BillSplitMapper {

    @Mapping(source = "order.id", target = "orderId")
    BillSplitDto toDto(BillSplit entity);

    @Mapping(source = "orderItem.id", target = "orderItemId")
    BillSplitItemDto toDto(BillSplitItem entity);

    @Mapping(target = "order", ignore = true)
    @Mapping(target = "splitItems", ignore = true)
    BillSplit toEntity(BillSplitDto dto);

    @Mapping(target = "billSplit", ignore = true)
    @Mapping(target = "orderItem", ignore = true)
    BillSplitItem toEntity(BillSplitItemDto dto);
}
