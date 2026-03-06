package com.cafe.pos.modules.menu.entity;

import com.cafe.pos.common.entity.AbstractEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "menu_item_variant")
@Getter
@Setter
public class MenuItemVariant extends AbstractEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "menu_item_id")
    private MenuItem menuItem;

    private String name;

    @Column(name = "price_override")
    private BigDecimal priceOverride;

    @Column(name = "is_active")
    private boolean isActive = true;
}
