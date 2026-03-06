package com.cafe.pos.modules.menu.entity;

import com.cafe.pos.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "menu_modifier_group")
@Getter
@Setter
public class MenuModifierGroup extends BaseEntity {

    private String name;

    @Column(name = "min_selection")
    private int minSelection;

    @Column(name = "max_selection")
    private int maxSelection;

    @OneToMany(mappedBy = "modifierGroup", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MenuModifier> modifiers = new ArrayList<>();
}
