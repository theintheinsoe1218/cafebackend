package com.cafe.pos.modules.order.entity;

import com.cafe.pos.common.entity.BaseEntity;
import com.cafe.pos.modules.auth.entity.Branch;
import com.cafe.pos.modules.auth.entity.UserAccount;
import com.cafe.pos.modules.table.entity.CafeTable;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "`order` @")
@Getter
@Setter
public class Order extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "branch_id")
    private Branch branch;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "table_id")
    private CafeTable table;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private UserAccount user;

    @Column(name = "order_type")
    private String orderType; // DINE_IN, TAKEAWAY, QR_ORDER

    private String status = "PENDING";

    @Column(name = "total_amount")
    private BigDecimal totalAmount = BigDecimal.ZERO;

    @Column(name = "tax_amount")
    private BigDecimal taxAmount = BigDecimal.ZERO;

    @Column(name = "discount_amount")
    private BigDecimal discountAmount = BigDecimal.ZERO;

    @Column(name = "payable_amount")
    private BigDecimal payableAmount = BigDecimal.ZERO;

    @Column(name = "is_paid")
    private boolean isPaid = false;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> items = new ArrayList<>();
}
