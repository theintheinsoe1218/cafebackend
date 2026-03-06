package com.cafe.pos.modules.inventory.entity;

import com.cafe.pos.common.entity.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "supplier")
@Getter
@Setter
public class Supplier extends BaseEntity {
    private String name;
    private String contactName;
    private String phone;
    private String email;
    private String address;
}
