package com.cafe.pos.modules.menu.dto;

import lombok.Data;
import java.util.List;

@Data
public class MenuCategoryDto {
    private Long id;
    private String name;
    private String description;
    private String imageUrl;
    private int displayOrder;
    private boolean isActive;
    private List<MenuItemDto> items;
}
