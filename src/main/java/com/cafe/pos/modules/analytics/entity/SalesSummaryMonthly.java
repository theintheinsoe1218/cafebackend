package com.cafe.pos.modules.analytics.entity;

import com.cafe.pos.modules.auth.entity.Branch;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "sales_summary_monthly")
@Getter
@Setter
public class SalesSummaryMonthly {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "branch_id")
    private Branch branch;

    @Column(name = "summary_year")
    private Integer summaryYear;

    @Column(name = "summary_month")
    private Integer summaryMonth;

    @Column(name = "total_sales")
    private BigDecimal totalSales = BigDecimal.ZERO;

    @Column(name = "total_orders")
    private Integer totalOrders = 0;
}
