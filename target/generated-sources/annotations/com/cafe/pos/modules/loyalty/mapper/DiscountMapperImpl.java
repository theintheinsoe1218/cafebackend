package com.cafe.pos.modules.loyalty.mapper;

import com.cafe.pos.modules.loyalty.dto.DiscountDto;
import com.cafe.pos.modules.loyalty.dto.DiscountRuleDto;
import com.cafe.pos.modules.loyalty.entity.Discount;
import com.cafe.pos.modules.loyalty.entity.DiscountRule;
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
public class DiscountMapperImpl implements DiscountMapper {

    @Override
    public DiscountDto toDto(Discount entity) {
        if ( entity == null ) {
            return null;
        }

        DiscountDto discountDto = new DiscountDto();

        discountDto.setActive( entity.isActive() );
        discountDto.setDescription( entity.getDescription() );
        discountDto.setDiscountType( entity.getDiscountType() );
        discountDto.setDiscountValue( entity.getDiscountValue() );
        discountDto.setId( entity.getId() );
        discountDto.setMaxDiscountAmount( entity.getMaxDiscountAmount() );
        discountDto.setName( entity.getName() );
        discountDto.setRules( discountRuleListToDiscountRuleDtoList( entity.getRules() ) );
        discountDto.setValidFrom( entity.getValidFrom() );
        discountDto.setValidUntil( entity.getValidUntil() );

        return discountDto;
    }

    @Override
    public DiscountRuleDto toDto(DiscountRule entity) {
        if ( entity == null ) {
            return null;
        }

        DiscountRuleDto discountRuleDto = new DiscountRuleDto();

        discountRuleDto.setId( entity.getId() );
        discountRuleDto.setRuleType( entity.getRuleType() );
        discountRuleDto.setRuleValue( entity.getRuleValue() );

        return discountRuleDto;
    }

    @Override
    public Discount toEntity(DiscountDto dto) {
        if ( dto == null ) {
            return null;
        }

        Discount discount = new Discount();

        discount.setId( dto.getId() );
        discount.setActive( dto.isActive() );
        discount.setDescription( dto.getDescription() );
        discount.setDiscountType( dto.getDiscountType() );
        discount.setDiscountValue( dto.getDiscountValue() );
        discount.setMaxDiscountAmount( dto.getMaxDiscountAmount() );
        discount.setName( dto.getName() );
        discount.setRules( discountRuleDtoListToDiscountRuleList( dto.getRules() ) );
        discount.setValidFrom( dto.getValidFrom() );
        discount.setValidUntil( dto.getValidUntil() );

        return discount;
    }

    @Override
    public DiscountRule toEntity(DiscountRuleDto dto) {
        if ( dto == null ) {
            return null;
        }

        DiscountRule discountRule = new DiscountRule();

        discountRule.setId( dto.getId() );
        discountRule.setRuleType( dto.getRuleType() );
        discountRule.setRuleValue( dto.getRuleValue() );

        return discountRule;
    }

    protected List<DiscountRuleDto> discountRuleListToDiscountRuleDtoList(List<DiscountRule> list) {
        if ( list == null ) {
            return null;
        }

        List<DiscountRuleDto> list1 = new ArrayList<DiscountRuleDto>( list.size() );
        for ( DiscountRule discountRule : list ) {
            list1.add( toDto( discountRule ) );
        }

        return list1;
    }

    protected List<DiscountRule> discountRuleDtoListToDiscountRuleList(List<DiscountRuleDto> list) {
        if ( list == null ) {
            return null;
        }

        List<DiscountRule> list1 = new ArrayList<DiscountRule>( list.size() );
        for ( DiscountRuleDto discountRuleDto : list ) {
            list1.add( toEntity( discountRuleDto ) );
        }

        return list1;
    }
}
