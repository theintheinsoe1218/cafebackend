package com.cafe.pos.modules.loyalty.mapper;

import com.cafe.pos.modules.loyalty.dto.DiscountDto;
import com.cafe.pos.modules.loyalty.dto.DiscountRuleDto;
import com.cafe.pos.modules.loyalty.entity.Discount;
import com.cafe.pos.modules.loyalty.entity.DiscountRule;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DiscountMapper {

    DiscountDto toDto(Discount entity);

    DiscountRuleDto toDto(DiscountRule entity);

    @Mapping(target = "tenantId", ignore = true)
    Discount toEntity(DiscountDto dto);

    @Mapping(target = "discount", ignore = true)
    DiscountRule toEntity(DiscountRuleDto dto);
}
