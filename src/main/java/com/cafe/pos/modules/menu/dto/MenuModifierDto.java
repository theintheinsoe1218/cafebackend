package com.cafe.pos.modules.menu.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class MenuModifierDto {
    private Long id;
    private String name;
    private BigDecimal price;
    private boolean isActive;
}
