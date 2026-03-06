package com.cafe.pos.modules.kitchen.repository;

import com.cafe.pos.modules.kitchen.entity.KitchenOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface KitchenOrderRepository extends JpaRepository<KitchenOrder, Long> {
    List<KitchenOrder> findByStationIdAndStatus(Long stationId, String status);

    List<KitchenOrder> findByStatus(String status);
}
