package com.cafe.pos.modules.order.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class OrderDto {
    private Long id;
    private Long branchId;
    private Long tableId;
    private String orderType;
    private String status;
    private BigDecimal totalAmount;
    private BigDecimal taxAmount;
    private BigDecimal discountAmount;
    private BigDecimal payableAmount;
    private boolean isPaid;
    private List<OrderItemDto> items;
}
