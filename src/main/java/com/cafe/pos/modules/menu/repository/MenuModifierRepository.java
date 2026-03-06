package com.cafe.pos.modules.menu.repository;

import com.cafe.pos.modules.menu.entity.MenuModifier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuModifierRepository extends JpaRepository<MenuModifier, Long> {
}
