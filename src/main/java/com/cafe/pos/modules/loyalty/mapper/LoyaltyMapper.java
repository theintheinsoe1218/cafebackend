package com.cafe.pos.modules.loyalty.mapper;

import com.cafe.pos.modules.loyalty.dto.CustomerDto;
import com.cafe.pos.modules.loyalty.dto.CustomerLoyaltyDto;
import com.cafe.pos.modules.loyalty.dto.LoyaltyProgramDto;
import com.cafe.pos.modules.loyalty.entity.Customer;
import com.cafe.pos.modules.loyalty.entity.CustomerLoyalty;
import com.cafe.pos.modules.loyalty.entity.LoyaltyProgram;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LoyaltyMapper {

    CustomerDto toDto(Customer entity);

    @Mapping(target = "tenantId", ignore = true)
    Customer toEntity(CustomerDto dto);

    LoyaltyProgramDto toDto(LoyaltyProgram entity);

    @Mapping(target = "tenantId", ignore = true)
    LoyaltyProgram toEntity(LoyaltyProgramDto dto);

    @Mapping(source = "customer.id", target = "customerId")
    @Mapping(source = "loyaltyProgram.id", target = "loyaltyProgramId")
    CustomerLoyaltyDto toDto(CustomerLoyalty entity);

    @Mapping(target = "customer", ignore = true)
    @Mapping(target = "loyaltyProgram", ignore = true)
    CustomerLoyalty toEntity(CustomerLoyaltyDto dto);
}
