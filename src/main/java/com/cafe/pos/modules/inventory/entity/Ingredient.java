package com.cafe.pos.modules.inventory.entity;

import com.cafe.pos.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "ingredient")
@Getter
@Setter
public class Ingredient extends BaseEntity {
    private String name;
    private String unit; // kg, l, pcs

    @Column(name = "minimum_stock_level")
    private BigDecimal minimumStockLevel = BigDecimal.ZERO;
}
