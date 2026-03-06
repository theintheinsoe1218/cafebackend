package com.cafe.pos.modules.auth.entity;

import com.cafe.pos.common.entity.AbstractEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tenant")
@Getter
@Setter
public class Tenant extends AbstractEntity {
    private String name;
    private String domain;
    private String status;
}
