package com.ipizza.menu.repository;

import com.ipizza.menu.model.MenuItemVariant;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface MenuItemVariantRepository extends JpaRepository<MenuItemVariant, UUID> {
}
