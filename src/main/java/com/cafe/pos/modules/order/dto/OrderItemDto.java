package com.cafe.pos.modules.order.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class OrderItemDto {
    private Long id;
    private Long menuItemId;
    private Long variantId;
    private int quantity;
    private BigDecimal unitPrice;
    private BigDecimal subTotal;
    private String status;
    private String notes;
}
