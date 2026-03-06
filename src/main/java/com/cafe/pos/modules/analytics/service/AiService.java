package com.cafe.pos.modules.analytics.service;

import com.cafe.pos.modules.analytics.entity.AiInventoryPrediction;
import com.cafe.pos.modules.analytics.repository.AiInventoryPredictionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AiService {

    private final AiInventoryPredictionRepository predictionRepository;

    public List<AiInventoryPrediction> getInventoryPredictions(Long ingredientId) {
        return predictionRepository.findByIngredientId(ingredientId);
    }

    public BigDecimal predictStockLevel(Long ingredientId) {
        // Placeholder for AI/ML logic
        // In a real scenario, this would call an external AI model or run a local
        // script
        return new BigDecimal("10.5");
    }
}
