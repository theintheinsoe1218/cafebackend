package com.cafe.pos.modules.loyalty.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "discount_rule")
@Getter
@Setter
public class DiscountRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "discount_id")
    private Discount discount;

    @Column(name = "rule_type")
    private String ruleType; // MIN_ORDER_AMOUNT, SPECIFIC_CATEGORY, SPECIFIC_ITEM

    @Column(name = "rule_value")
    private String ruleValue;
}
