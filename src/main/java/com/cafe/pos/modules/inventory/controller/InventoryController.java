package com.cafe.pos.modules.inventory.controller;

import com.cafe.pos.common.api.ApiResponse;
import com.cafe.pos.modules.inventory.dto.IngredientDto;
import com.cafe.pos.modules.inventory.dto.RecipeDto;
import com.cafe.pos.modules.inventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @GetMapping("/ingredients")
    public ResponseEntity<ApiResponse<List<IngredientDto>>> getIngredients() {
        return ResponseEntity.ok(ApiResponse.success(inventoryService.getAllIngredients()));
    }

    @PostMapping("/ingredients")
    public ResponseEntity<ApiResponse<IngredientDto>> createIngredient(@RequestBody IngredientDto dto) {
        return ResponseEntity.ok(ApiResponse.success(inventoryService.createIngredient(dto), "Ingredient created"));
    }

    @PostMapping("/stock")
    public ResponseEntity<ApiResponse<Void>> updateStock(
            @RequestParam Long branchId, @RequestParam Long ingredientId, @RequestParam BigDecimal quantity) {
        inventoryService.updateStock(branchId, ingredientId, quantity);
        return ResponseEntity.ok(ApiResponse.success(null, "Stock updated"));
    }

    @PostMapping("/recipes")
    public ResponseEntity<ApiResponse<RecipeDto>> saveRecipe(@RequestBody RecipeDto dto) {
        return ResponseEntity.ok(ApiResponse.success(inventoryService.saveRecipe(dto), "Recipe saved"));
    }
}
