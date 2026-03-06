package com.cafe.pos.modules.table.repository;

import com.cafe.pos.modules.table.entity.CafeTable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TableRepository extends JpaRepository<CafeTable, Long> {
    List<CafeTable> findByBranchId(Long branchId);

    Optional<CafeTable> findByBranchIdAndTableNumber(Long branchId, String tableNumber);
}
