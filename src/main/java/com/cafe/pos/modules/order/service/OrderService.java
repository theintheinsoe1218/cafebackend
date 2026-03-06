package com.cafe.pos.modules.order.service;

import com.cafe.pos.modules.auth.repository.BranchRepository;
import com.cafe.pos.modules.menu.repository.MenuItemRepository;
import com.cafe.pos.modules.order.dto.OrderDto;
import com.cafe.pos.modules.order.dto.OrderItemDto;
import com.cafe.pos.modules.order.entity.Order;
import com.cafe.pos.modules.order.entity.OrderItem;
import com.cafe.pos.modules.order.mapper.OrderMapper;
import com.cafe.pos.modules.order.repository.OrderRepository;
import com.cafe.pos.modules.table.repository.TableRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final BranchRepository branchRepository;
    private final TableRepository tableRepository;
    private final MenuItemRepository menuItemRepository;

    public List<OrderDto> getOrdersByBranch(Long branchId) {
        return orderRepository.findByBranchId(branchId).stream()
                .map(orderMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public OrderDto createOrder(OrderDto orderDto) {
        Order order = orderMapper.toEntity(orderDto);
        order.setBranch(branchRepository.findById(orderDto.getBranchId())
                .orElseThrow(() -> new RuntimeException("Branch not found")));

        if (orderDto.getTableId() != null) {
            order.setTable(tableRepository.findById(orderDto.getTableId())
                    .orElseThrow(() -> new RuntimeException("Table not found")));
        }

        BigDecimal total = BigDecimal.ZERO;
        for (OrderItemDto itemDto : orderDto.getItems()) {
            OrderItem item = orderMapper.toEntity(itemDto);
            item.setOrder(order);
            item.setMenuItem(menuItemRepository.findById(itemDto.getMenuItemId())
                    .orElseThrow(() -> new RuntimeException("Menu item not found")));

            // Basic calculation for now
            item.setSubTotal(item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity())));
            total = total.add(item.getSubTotal());
            order.getItems().add(item);
        }

        order.setTotalAmount(total);
        order.setPayableAmount(total); // Simplification: No tax/discount logic yet

        Order savedOrder = orderRepository.save(order);
        return orderMapper.toDto(savedOrder);
    }

    @Transactional
    public OrderDto updateOrderStatus(Long orderId, String status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        return orderMapper.toDto(orderRepository.save(order));
    }
}
