package com.cafe.pos.modules.menu.dto;

import lombok.Data;
import java.util.List;

@Data
public class MenuModifierGroupDto {
    private Long id;
    private String name;
    private int minSelection;
    private int maxSelection;
    private List<MenuModifierDto> modifiers;
}
