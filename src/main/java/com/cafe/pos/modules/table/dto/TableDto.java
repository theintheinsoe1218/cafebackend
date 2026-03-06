package com.cafe.pos.modules.table.dto;

import lombok.Data;

@Data
public class TableDto {
    private Long id;
    private Long branchId;
    private String tableNumber;
    private int capacity;
    private String status;
    private String qrCodeUrl;
}
