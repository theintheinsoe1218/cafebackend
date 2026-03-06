package com.cafe.pos.modules.loyalty.dto;

import lombok.Data;

@Data
public class CustomerDto {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private boolean isActive;
}
