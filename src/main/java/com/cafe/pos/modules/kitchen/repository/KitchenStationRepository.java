package com.cafe.pos.modules.kitchen.repository;

import com.cafe.pos.modules.kitchen.entity.KitchenStation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface KitchenStationRepository extends JpaRepository<KitchenStation, Long> {
    List<KitchenStation> findByBranchId(Long branchId);
}
