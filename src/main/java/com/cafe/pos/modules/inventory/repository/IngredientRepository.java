package com.cafe.pos.modules.inventory.repository;

import com.cafe.pos.modules.inventory.entity.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IngredientRepository extends JpaRepository<Ingredient, Long> {
}
