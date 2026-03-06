package com.cafe.pos.modules.table.entity;

import com.cafe.pos.common.entity.BaseEntity;
import com.cafe.pos.modules.auth.entity.Branch;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "cafe_table")
@Getter
@Setter
public class CafeTable extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "branch_id")
    private Branch branch;

    @Column(name = "table_number")
    private String tableNumber;

    private int capacity;

    private String status = "AVAILABLE"; // AVAILABLE, OCCUPIED, RESERVED

    @Column(name = "qr_code_url")
    private String qrCodeUrl;
}
