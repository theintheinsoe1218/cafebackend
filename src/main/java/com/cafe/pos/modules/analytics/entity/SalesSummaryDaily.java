package com.cafe.pos.modules.analytics.entity;

import com.cafe.pos.modules.auth.entity.Branch;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "sales_summary_daily")
@Getter
@Setter
public class SalesSummaryDaily {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "branch_id")
    private Branch branch;

    @Column(name = "summary_date")
    private LocalDate summaryDate;

    @Column(name = "total_sales")
    private BigDecimal totalSales = BigDecimal.ZERO;

    @Column(name = "total_orders")
    private Integer totalOrders = 0;

    @Column(name = "total_tax")
    private BigDecimal totalTax = BigDecimal.ZERO;

    @Column(name = "total_discount")
    private BigDecimal totalDiscount = BigDecimal.ZERO;
}
