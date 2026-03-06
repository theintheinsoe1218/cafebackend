package com.cafe.pos.modules.inventory.repository;

import com.cafe.pos.modules.inventory.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierRepository extends JpaRepository<Supplier, Long> {
}
