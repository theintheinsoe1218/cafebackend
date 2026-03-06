package com.cafe.pos.modules.menu.controller;

import com.cafe.pos.common.api.ApiResponse;
import com.cafe.pos.modules.menu.dto.MenuCategoryDto;
import com.cafe.pos.modules.menu.dto.MenuItemDto;
import com.cafe.pos.modules.menu.service.MenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu")
@RequiredArgsConstructor
public class MenuController {

    private final MenuService menuService;

    @GetMapping("/categories")
    public ResponseEntity<ApiResponse<List<MenuCategoryDto>>> getCategories(
            @RequestParam(defaultValue = "true") boolean onlyActive) {
        return ResponseEntity.ok(ApiResponse.success(menuService.getAllCategories(onlyActive)));
    }

    @PostMapping("/categories")
    public ResponseEntity<ApiResponse<MenuCategoryDto>> createCategory(@RequestBody MenuCategoryDto dto) {
        return ResponseEntity.ok(ApiResponse.success(menuService.createCategory(dto), "Category created"));
    }

    @GetMapping("/items")
    public ResponseEntity<ApiResponse<List<MenuItemDto>>> getItemsByCategory(@RequestParam Long categoryId) {
        return ResponseEntity.ok(ApiResponse.success(menuService.getItemsByCategory(categoryId)));
    }

    @PostMapping("/items")
    public ResponseEntity<ApiResponse<MenuItemDto>> createMenuItem(@RequestBody MenuItemDto dto) {
        return ResponseEntity.ok(ApiResponse.success(menuService.createMenuItem(dto), "Menu item created"));
    }
}
