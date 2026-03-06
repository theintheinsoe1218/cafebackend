package com.cafe.pos.modules.payment.service;

import com.cafe.pos.modules.order.entity.Order;
import com.cafe.pos.modules.order.repository.OrderRepository;
import com.cafe.pos.modules.payment.dto.*;
import com.cafe.pos.modules.payment.entity.*;
import com.cafe.pos.modules.payment.mapper.BillSplitMapper;
import com.cafe.pos.modules.payment.mapper.PaymentMapper;
import com.cafe.pos.modules.payment.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final PaymentTransactionRepository transactionRepository;
    private final PaymentMethodRepository paymentMethodRepository;
    private final OrderRepository orderRepository;
    private final BillSplitRepository billSplitRepository;
    private final PaymentMapper paymentMapper;
    private final BillSplitMapper billSplitMapper;

    public List<PaymentMethodDto> getActivePaymentMethods() {
        return paymentMethodRepository.findByIsActiveTrue().stream()
                .map(paymentMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public PaymentDto processPayment(Long orderId, List<PaymentTransactionDto> transactionDtos) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (order.isPaid()) {
            throw new RuntimeException("Order is already paid");
        }

        Payment payment = paymentRepository.findByOrderId(orderId)
                .orElseGet(() -> {
                    Payment p = new Payment();
                    p.setOrder(order);
                    p.setTotalAmount(order.getPayableAmount());
                    return paymentRepository.save(p);
                });

        BigDecimal totalPaid = payment.getTransactions().stream()
                .map(PaymentTransaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        for (PaymentTransactionDto txDto : transactionDtos) {
            PaymentTransaction tx = paymentMapper.toEntity(txDto);
            tx.setPayment(payment);
            tx.setPaymentMethod(paymentMethodRepository.findById(txDto.getPaymentMethodId())
                    .orElseThrow(() -> new RuntimeException("Payment method not found")));

            transactionRepository.save(tx);
            totalPaid = totalPaid.add(tx.getAmount());
        }

        if (totalPaid.compareTo(payment.getTotalAmount()) >= 0) {
            payment.setPaymentStatus("COMPLETED");
            order.setPaid(true);
            order.setStatus("COMPLETED");
            orderRepository.save(order);
        } else {
            payment.setPaymentStatus("PARTIAL");
        }

        return paymentMapper.toDto(paymentRepository.save(payment));
    }

    @Transactional
    public BillSplitDto createBillSplit(BillSplitDto splitDto) {
        BillSplit split = billSplitMapper.toEntity(splitDto);
        split.setOrder(orderRepository.findById(splitDto.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found")));

        // Logic for auto-calculating split items could go here based on splitType
        // For now, assume split items are provided in the DTO

        return billSplitMapper.toDto(billSplitRepository.save(split));
    }
}
