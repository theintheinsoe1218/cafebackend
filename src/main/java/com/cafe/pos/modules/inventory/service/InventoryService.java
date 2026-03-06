package com.cafe.pos.modules.inventory.service;

import com.cafe.pos.modules.inventory.dto.IngredientDto;
import com.cafe.pos.modules.inventory.dto.IngredientStockDto;
import com.cafe.pos.modules.inventory.dto.RecipeDto;
import com.cafe.pos.modules.inventory.entity.*;
import com.cafe.pos.modules.inventory.mapper.InventoryMapper;
import com.cafe.pos.modules.inventory.mapper.RecipeMapper;
import com.cafe.pos.modules.inventory.repository.*;
import com.cafe.pos.modules.menu.repository.MenuItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final IngredientRepository ingredientRepository;
    private final IngredientStockRepository stockRepository;
    private final RecipeRepository recipeRepository;
    private final InventoryMapper inventoryMapper;
    private final RecipeMapper recipeMapper;
    private final MenuItemRepository menuItemRepository;

    public List<IngredientDto> getAllIngredients() {
        return ingredientRepository.findAll().stream()
                .map(inventoryMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public IngredientDto createIngredient(IngredientDto dto) {
        Ingredient ingredient = inventoryMapper.toEntity(dto);
        return inventoryMapper.toDto(ingredientRepository.save(ingredient));
    }

    @Transactional
    public void updateStock(Long branchId, Long ingredientId, BigDecimal quantity) {
        IngredientStock stock = stockRepository.findByBranchIdAndIngredientId(branchId, ingredientId)
                .orElseGet(() -> {
                    IngredientStock s = new IngredientStock();
                    s.setIngredient(ingredientRepository.findById(ingredientId)
                            .orElseThrow(() -> new RuntimeException("Ingredient not found")));
                    // branch setting logic would go here
                    return s;
                });

        stock.setAvailableQuantity(stock.getAvailableQuantity().add(quantity));
        stockRepository.save(stock);
    }

    @Transactional
    public RecipeDto saveRecipe(RecipeDto dto) {
        Recipe recipe = recipeMapper.toEntity(dto);
        if (dto.getMenuItemId() != null) {
            recipe.setMenuItem(menuItemRepository.findById(dto.getMenuItemId()).orElse(null));
        }

        for (RecipeItem item : recipe.getRecipeItems()) {
            item.setRecipe(recipe);
        }

        return recipeMapper.toDto(recipeRepository.save(recipe));
    }
}
