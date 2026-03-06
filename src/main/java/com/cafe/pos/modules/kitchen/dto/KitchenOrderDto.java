package com.cafe.pos.modules.kitchen.dto;

import lombok.Data;
import java.util.List;

@Data
public class KitchenOrderDto {
    private Long id;
    private Long orderId;
    private Long stationId;
    private String status;
    private List<KitchenOrderItemDto> kitchenItems;
}
