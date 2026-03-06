package com.cafe.pos.modules.loyalty.entity;

import com.cafe.pos.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "discount")
@Getter
@Setter
public class Discount extends BaseEntity {
    private String name;
    private String description;

    @Column(name = "discount_type")
    private String discountType; // PERCENTAGE, FIXED_AMOUNT

    @Column(name = "discount_value")
    private BigDecimal discountValue;

    @Column(name = "max_discount_amount")
    private BigDecimal maxDiscountAmount;

    @Column(name = "valid_from")
    private LocalDateTime validFrom;

    @Column(name = "valid_until")
    private LocalDateTime validUntil;

    @Column(name = "is_active")
    private boolean isActive = true;

    @jakarta.persistence.OneToMany(mappedBy = "discount", cascade = jakarta.persistence.CascadeType.ALL, orphanRemoval = true)
    private java.util.List<DiscountRule> rules = new java.util.ArrayList<>();
}
