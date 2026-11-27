package com.ipizza.menu.dto;

import com.ipizza.menu.model.ItemCategory;
import com.ipizza.menu.model.MenuItem;
import java.util.List;
import java.util.UUID;

public record MenuItemResponse(
    UUID id,
    String name,
    String description,
    ItemCategory category,
    boolean available,
    List<VariantResponse> variants
) {
    public static MenuItemResponse from(MenuItem item) {
        return new MenuItemResponse(
            item.getId(),
            item.getName(),
            item.getDescription(),
            item.getCategory(),
            item.isAvailable(),
            item.getVariants().stream().map(VariantResponse::from).toList()
        );
    }
}
