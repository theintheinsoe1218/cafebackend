package com.cafe.pos.modules.menu.repository;

import com.cafe.pos.modules.menu.entity.MenuItemVariant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuItemVariantRepository extends JpaRepository<MenuItemVariant, Long> {
}
