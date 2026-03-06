package com.cafe.pos.modules.payment.entity;

import com.cafe.pos.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "payment_method")
@Getter
@Setter
public class PaymentMethod extends BaseEntity {
    private String name; // CASH, CARD, MOBILE

    @Column(name = "is_active")
    private boolean isActive = true;
}
