package com.cafe.pos.modules.loyalty.entity;

import com.cafe.pos.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "loyalty_program")
@Getter
@Setter
public class LoyaltyProgram extends BaseEntity {
    private String name;
    private String description;

    @Column(name = "points_per_currency")
    private BigDecimal pointsPerCurrency = BigDecimal.ONE;

    @Column(name = "currency_per_point")
    private BigDecimal currencyPerPoint = new BigDecimal("0.01"); // 100 points = 1 currency

    @Column(name = "is_active")
    private boolean isActive = true;
}
