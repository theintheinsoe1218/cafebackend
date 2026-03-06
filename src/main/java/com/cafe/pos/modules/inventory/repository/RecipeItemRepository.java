package com.cafe.pos.modules.inventory.repository;

import com.cafe.pos.modules.inventory.entity.RecipeItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecipeItemRepository extends JpaRepository<RecipeItem, Long> {
}
