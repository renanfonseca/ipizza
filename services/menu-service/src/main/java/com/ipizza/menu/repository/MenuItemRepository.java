// repository/MenuItemRepository.java
package com.ipizza.menu.repository;

import com.ipizza.menu.model.ItemCategory;
import com.ipizza.menu.model.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface MenuItemRepository extends JpaRepository<MenuItem, UUID> {
    List<MenuItem> findAllByAvailableTrue();
    List<MenuItem> findAllByCategoryAndAvailableTrue(ItemCategory category);
    boolean existsByNameIgnoreCase(String name);
}
