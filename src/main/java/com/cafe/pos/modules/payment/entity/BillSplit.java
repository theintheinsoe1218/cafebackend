package com.cafe.pos.modules.payment.entity;

import com.cafe.pos.modules.order.entity.Order;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "bill_split")
@Getter
@Setter
public class BillSplit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private Order order;

    @Column(name = "split_type")
    private String splitType; // EQUAL, BY_ITEM, BY_QUANTITY

    @Column(name = "total_parts")
    private Integer totalParts;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @OneToMany(mappedBy = "billSplit", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BillSplitItem> splitItems = new ArrayList<>();
}
