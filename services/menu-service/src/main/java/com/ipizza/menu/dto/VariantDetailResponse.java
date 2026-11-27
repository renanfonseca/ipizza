package com.ipizza.menu.dto;

import com.ipizza.menu.model.MenuItemVariant;
import java.math.BigDecimal;
import java.util.UUID;

public record VariantDetailResponse(
    UUID variantId,
    UUID menuItemId,
    String itemName,
    String sizeLabel,
    BigDecimal price,
    boolean available
) {
    public static VariantDetailResponse from(MenuItemVariant v) {
        return new VariantDetailResponse(
            v.getId(),
            v.getMenuItem().getId(),
            v.getMenuItem().getName(),
            v.getSizeLabel(),
            v.getPrice(),
            v.isAvailable() && v.getMenuItem().isAvailable()
        );
    }
}
