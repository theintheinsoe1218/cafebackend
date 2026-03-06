package com.cafe.pos.modules.kitchen.entity;

import com.cafe.pos.common.entity.AbstractEntity;
import com.cafe.pos.modules.auth.entity.Branch;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "kitchen_station")
@Getter
@Setter
public class KitchenStation extends AbstractEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "branch_id")
    private Branch branch;

    private String name;
}
