package com.cafe.pos.modules.order.repository;

import com.cafe.pos.modules.order.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByBranchId(Long branchId);

    List<Order> findByStatus(String status);
}
