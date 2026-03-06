package com.cafe.pos.modules.loyalty.mapper;

import com.cafe.pos.modules.loyalty.dto.CustomerDto;
import com.cafe.pos.modules.loyalty.dto.CustomerLoyaltyDto;
import com.cafe.pos.modules.loyalty.dto.LoyaltyProgramDto;
import com.cafe.pos.modules.loyalty.entity.Customer;
import com.cafe.pos.modules.loyalty.entity.CustomerLoyalty;
import com.cafe.pos.modules.loyalty.entity.LoyaltyProgram;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-06T11:32:25+0630",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 1.4.200.v20221012-0724, environment: Java 17.0.4.1 (Eclipse Adoptium)"
)
@Component
public class LoyaltyMapperImpl implements LoyaltyMapper {

    @Override
    public CustomerDto toDto(Customer entity) {
        if ( entity == null ) {
            return null;
        }

        CustomerDto customerDto = new CustomerDto();

        customerDto.setActive( entity.isActive() );
        customerDto.setEmail( entity.getEmail() );
        customerDto.setId( entity.getId() );
        customerDto.setName( entity.getName() );
        customerDto.setPhone( entity.getPhone() );

        return customerDto;
    }

    @Override
    public Customer toEntity(CustomerDto dto) {
        if ( dto == null ) {
            return null;
        }

        Customer customer = new Customer();

        customer.setId( dto.getId() );
        customer.setActive( dto.isActive() );
        customer.setEmail( dto.getEmail() );
        customer.setName( dto.getName() );
        customer.setPhone( dto.getPhone() );

        return customer;
    }

    @Override
    public LoyaltyProgramDto toDto(LoyaltyProgram entity) {
        if ( entity == null ) {
            return null;
        }

        LoyaltyProgramDto loyaltyProgramDto = new LoyaltyProgramDto();

        loyaltyProgramDto.setActive( entity.isActive() );
        loyaltyProgramDto.setCurrencyPerPoint( entity.getCurrencyPerPoint() );
        loyaltyProgramDto.setDescription( entity.getDescription() );
        loyaltyProgramDto.setId( entity.getId() );
        loyaltyProgramDto.setName( entity.getName() );
        loyaltyProgramDto.setPointsPerCurrency( entity.getPointsPerCurrency() );

        return loyaltyProgramDto;
    }

    @Override
    public LoyaltyProgram toEntity(LoyaltyProgramDto dto) {
        if ( dto == null ) {
            return null;
        }

        LoyaltyProgram loyaltyProgram = new LoyaltyProgram();

        loyaltyProgram.setId( dto.getId() );
        loyaltyProgram.setActive( dto.isActive() );
        loyaltyProgram.setCurrencyPerPoint( dto.getCurrencyPerPoint() );
        loyaltyProgram.setDescription( dto.getDescription() );
        loyaltyProgram.setName( dto.getName() );
        loyaltyProgram.setPointsPerCurrency( dto.getPointsPerCurrency() );

        return loyaltyProgram;
    }

    @Override
    public CustomerLoyaltyDto toDto(CustomerLoyalty entity) {
        if ( entity == null ) {
            return null;
        }

        CustomerLoyaltyDto customerLoyaltyDto = new CustomerLoyaltyDto();

        customerLoyaltyDto.setCustomerId( entityCustomerId( entity ) );
        customerLoyaltyDto.setLoyaltyProgramId( entityLoyaltyProgramId( entity ) );
        customerLoyaltyDto.setId( entity.getId() );
        customerLoyaltyDto.setPointsBalance( entity.getPointsBalance() );

        return customerLoyaltyDto;
    }

    @Override
    public CustomerLoyalty toEntity(CustomerLoyaltyDto dto) {
        if ( dto == null ) {
            return null;
        }

        CustomerLoyalty customerLoyalty = new CustomerLoyalty();

        customerLoyalty.setId( dto.getId() );
        customerLoyalty.setPointsBalance( dto.getPointsBalance() );

        return customerLoyalty;
    }

    private Long entityCustomerId(CustomerLoyalty customerLoyalty) {
        if ( customerLoyalty == null ) {
            return null;
        }
        Customer customer = customerLoyalty.getCustomer();
        if ( customer == null ) {
            return null;
        }
        Long id = customer.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long entityLoyaltyProgramId(CustomerLoyalty customerLoyalty) {
        if ( customerLoyalty == null ) {
            return null;
        }
        LoyaltyProgram loyaltyProgram = customerLoyalty.getLoyaltyProgram();
        if ( loyaltyProgram == null ) {
            return null;
        }
        Long id = loyaltyProgram.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
