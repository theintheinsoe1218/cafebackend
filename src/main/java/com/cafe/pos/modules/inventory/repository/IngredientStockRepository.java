package com.cafe.pos.modules.inventory.repository;

import com.cafe.pos.modules.inventory.entity.IngredientStock;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface IngredientStockRepository extends JpaRepository<IngredientStock, Long> {
    Optional<IngredientStock> findByBranchIdAndIngredientId(Long branchId, Long ingredientId);
}
