package com.cafe.pos.modules.auth.entity;

import com.cafe.pos.common.entity.AbstractEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "permission")
@Getter
@Setter
public class Permission extends AbstractEntity {
    private String name;
    private String description;
}
