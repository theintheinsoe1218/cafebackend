package com.cafe.pos.modules.payment.mapper;

import com.cafe.pos.modules.payment.dto.PaymentDto;
import com.cafe.pos.modules.payment.dto.PaymentMethodDto;
import com.cafe.pos.modules.payment.dto.PaymentTransactionDto;
import com.cafe.pos.modules.payment.entity.Payment;
import com.cafe.pos.modules.payment.entity.PaymentMethod;
import com.cafe.pos.modules.payment.entity.PaymentTransaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PaymentMapper {

    @Mapping(source = "order.id", target = "orderId")
    PaymentDto toDto(Payment entity);

    @Mapping(source = "paymentMethod.id", target = "paymentMethodId")
    PaymentTransactionDto toDto(PaymentTransaction entity);

    PaymentMethodDto toDto(PaymentMethod entity);

    @Mapping(target = "order", ignore = true)
    @Mapping(target = "transactions", ignore = true)
    Payment toEntity(PaymentDto dto);

    @Mapping(target = "payment", ignore = true)
    @Mapping(target = "paymentMethod", ignore = true)
    PaymentTransaction toEntity(PaymentTransactionDto dto);

    @Mapping(target = "tenantId", ignore = true)
    PaymentMethod toEntity(PaymentMethodDto dto);
}
