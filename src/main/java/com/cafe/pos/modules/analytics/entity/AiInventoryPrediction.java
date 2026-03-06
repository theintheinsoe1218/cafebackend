package com.cafe.pos.modules.analytics.entity;

import com.cafe.pos.modules.inventory.entity.Ingredient;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "ai_inventory_prediction")
@Getter
@Setter
public class AiInventoryPrediction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ingredient_id")
    private Ingredient ingredient;

    @Column(name = "prediction_date")
    private LocalDate predictionDate;

    @Column(name = "predicted_quantity_needed")
    private BigDecimal predictedQuantityNeeded;

    @Column(name = "confidence_score")
    private BigDecimal confidenceScore;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
