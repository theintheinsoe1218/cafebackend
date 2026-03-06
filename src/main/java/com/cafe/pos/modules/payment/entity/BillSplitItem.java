package com.cafe.pos.modules.payment.entity;

import com.cafe.pos.modules.order.entity.OrderItem;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "bill_split_item")
@Getter
@Setter
public class BillSplitItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bill_split_id")
    private BillSplit billSplit;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_item_id")
    private OrderItem orderItem; // NULL if EQUAL split

    private BigDecimal amount;

    @Column(name = "is_paid")
    private boolean isPaid = false;
}
