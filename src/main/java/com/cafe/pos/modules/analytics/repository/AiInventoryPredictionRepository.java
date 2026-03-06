package com.cafe.pos.modules.analytics.repository;

import com.cafe.pos.modules.analytics.entity.AiInventoryPrediction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AiInventoryPredictionRepository extends JpaRepository<AiInventoryPrediction, Long> {
    List<AiInventoryPrediction> findByIngredientId(Long ingredientId);
}
