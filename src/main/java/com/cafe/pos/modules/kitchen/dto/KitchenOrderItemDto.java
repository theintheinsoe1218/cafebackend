package com.cafe.pos.modules.kitchen.dto;

import lombok.Data;

@Data
public class KitchenOrderItemDto {
    private Long id;
    private Long orderItemId;
    private String itemName;
    private String variantName;
    private int quantity;
}
