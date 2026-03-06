package com.cafe.pos.modules.inventory.repository;

import com.cafe.pos.modules.inventory.entity.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RecipeRepository extends JpaRepository<Recipe, Long> {
    Optional<Recipe> findByMenuItemId(Long menuItemId);

    Optional<Recipe> findByVariantId(Long variantId);
}
