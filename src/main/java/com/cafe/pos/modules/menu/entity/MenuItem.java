package com.cafe.pos.modules.menu.entity;

import com.cafe.pos.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "menu_item")
@Getter
@Setter
public class MenuItem extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private MenuCategory category;

    private String name;
    private String description;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "base_price")
    private BigDecimal basePrice;

    @Column(name = "is_taxable")
    private boolean isTaxable = true;

    @Column(name = "is_active")
    private boolean isActive = true;

    @OneToMany(mappedBy = "menuItem", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MenuItemVariant> variants = new ArrayList<>();
}
