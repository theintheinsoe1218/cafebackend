package com.cafe.pos.modules.auth.entity;

import com.cafe.pos.common.entity.AbstractEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "branch")
@Getter
@Setter
public class Branch extends AbstractEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tenant_id")
    private Tenant tenant;

    private String name;
    private String address;
    private String phone;
    private String email;

    @Column(name = "is_main")
    private boolean isMain;
}
