package com.cafe.pos.modules.menu.service;

import com.cafe.pos.modules.menu.dto.MenuCategoryDto;
import com.cafe.pos.modules.menu.dto.MenuItemDto;
import com.cafe.pos.modules.menu.entity.MenuCategory;
import com.cafe.pos.modules.menu.entity.MenuItem;
import com.cafe.pos.modules.menu.mapper.MenuMapper;
import com.cafe.pos.modules.menu.repository.MenuCategoryRepository;
import com.cafe.pos.modules.menu.repository.MenuItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MenuService {

    private final MenuCategoryRepository categoryRepository;
    private final MenuItemRepository menuItemRepository;
    private final MenuMapper menuMapper;

    public List<MenuCategoryDto> getAllCategories(boolean onlyActive) {
        List<MenuCategory> categories = onlyActive ? categoryRepository.findByIsActiveTrue()
                : categoryRepository.findAll();

        return categories.stream()
                .map(menuMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public MenuCategoryDto createCategory(MenuCategoryDto dto) {
        MenuCategory category = menuMapper.toEntity(dto);
        return menuMapper.toDto(categoryRepository.save(category));
    }

    @Transactional
    public MenuItemDto createMenuItem(MenuItemDto dto) {
        MenuItem menuItem = menuMapper.toEntity(dto);
        menuItem.setCategory(categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found")));

        return menuMapper.toDto(menuItemRepository.save(menuItem));
    }

    public List<MenuItemDto> getItemsByCategory(Long categoryId) {
        return menuItemRepository.findByCategoryId(categoryId).stream()
                .map(menuMapper::toDto)
                .collect(Collectors.toList());
    }
}
