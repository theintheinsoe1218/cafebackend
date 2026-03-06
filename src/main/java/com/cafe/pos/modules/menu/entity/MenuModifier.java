package com.cafe.pos.modules.menu.entity;

import com.cafe.pos.common.entity.AbstractEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "menu_modifier")
@Getter
@Setter
public class MenuModifier extends AbstractEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "modifier_group_id")
    private MenuModifierGroup modifierGroup;

    private String name;

    private BigDecimal price = BigDecimal.ZERO;

    @Column(name = "is_active")
    private boolean isActive = true;
}
