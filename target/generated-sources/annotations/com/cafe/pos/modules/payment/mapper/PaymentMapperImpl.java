package com.cafe.pos.modules.payment.mapper;

import com.cafe.pos.modules.order.entity.Order;
import com.cafe.pos.modules.payment.dto.PaymentDto;
import com.cafe.pos.modules.payment.dto.PaymentMethodDto;
import com.cafe.pos.modules.payment.dto.PaymentTransactionDto;
import com.cafe.pos.modules.payment.entity.Payment;
import com.cafe.pos.modules.payment.entity.PaymentMethod;
import com.cafe.pos.modules.payment.entity.PaymentTransaction;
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
public class PaymentMapperImpl implements PaymentMapper {

    @Override
    public PaymentDto toDto(Payment entity) {
        if ( entity == null ) {
            return null;
        }

        PaymentDto paymentDto = new PaymentDto();

        paymentDto.setOrderId( entityOrderId( entity ) );
        paymentDto.setCreatedAt( entity.getCreatedAt() );
        paymentDto.setId( entity.getId() );
        paymentDto.setPaymentStatus( entity.getPaymentStatus() );
        paymentDto.setTotalAmount( entity.getTotalAmount() );
        paymentDto.setTransactions( paymentTransactionListToPaymentTransactionDtoList( entity.getTransactions() ) );

        return paymentDto;
    }

    @Override
    public PaymentTransactionDto toDto(PaymentTransaction entity) {
        if ( entity == null ) {
            return null;
        }

        PaymentTransactionDto paymentTransactionDto = new PaymentTransactionDto();

        paymentTransactionDto.setPaymentMethodId( entityPaymentMethodId( entity ) );
        paymentTransactionDto.setAmount( entity.getAmount() );
        paymentTransactionDto.setCreatedAt( entity.getCreatedAt() );
        paymentTransactionDto.setId( entity.getId() );
        paymentTransactionDto.setStatus( entity.getStatus() );
        paymentTransactionDto.setTransactionReference( entity.getTransactionReference() );

        return paymentTransactionDto;
    }

    @Override
    public PaymentMethodDto toDto(PaymentMethod entity) {
        if ( entity == null ) {
            return null;
        }

        PaymentMethodDto paymentMethodDto = new PaymentMethodDto();

        paymentMethodDto.setActive( entity.isActive() );
        paymentMethodDto.setId( entity.getId() );
        paymentMethodDto.setName( entity.getName() );

        return paymentMethodDto;
    }

    @Override
    public Payment toEntity(PaymentDto dto) {
        if ( dto == null ) {
            return null;
        }

        Payment payment = new Payment();

        payment.setCreatedAt( dto.getCreatedAt() );
        payment.setId( dto.getId() );
        payment.setPaymentStatus( dto.getPaymentStatus() );
        payment.setTotalAmount( dto.getTotalAmount() );

        return payment;
    }

    @Override
    public PaymentTransaction toEntity(PaymentTransactionDto dto) {
        if ( dto == null ) {
            return null;
        }

        PaymentTransaction paymentTransaction = new PaymentTransaction();

        paymentTransaction.setAmount( dto.getAmount() );
        paymentTransaction.setCreatedAt( dto.getCreatedAt() );
        paymentTransaction.setId( dto.getId() );
        paymentTransaction.setStatus( dto.getStatus() );
        paymentTransaction.setTransactionReference( dto.getTransactionReference() );

        return paymentTransaction;
    }

    @Override
    public PaymentMethod toEntity(PaymentMethodDto dto) {
        if ( dto == null ) {
            return null;
        }

        PaymentMethod paymentMethod = new PaymentMethod();

        paymentMethod.setId( dto.getId() );
        paymentMethod.setActive( dto.isActive() );
        paymentMethod.setName( dto.getName() );

        return paymentMethod;
    }

    private Long entityOrderId(Payment payment) {
        if ( payment == null ) {
            return null;
        }
        Order order = payment.getOrder();
        if ( order == null ) {
            return null;
        }
        Long id = order.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    protected List<PaymentTransactionDto> paymentTransactionListToPaymentTransactionDtoList(List<PaymentTransaction> list) {
        if ( list == null ) {
            return null;
        }

        List<PaymentTransactionDto> list1 = new ArrayList<PaymentTransactionDto>( list.size() );
        for ( PaymentTransaction paymentTransaction : list ) {
            list1.add( toDto( paymentTransaction ) );
        }

        return list1;
    }

    private Long entityPaymentMethodId(PaymentTransaction paymentTransaction) {
        if ( paymentTransaction == null ) {
            return null;
        }
        PaymentMethod paymentMethod = paymentTransaction.getPaymentMethod();
        if ( paymentMethod == null ) {
            return null;
        }
        Long id = paymentMethod.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
