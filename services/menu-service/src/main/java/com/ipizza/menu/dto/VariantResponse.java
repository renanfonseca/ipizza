package com.ipizza.menu.dto;

import com.ipizza.menu.model.MenuItemVariant;
import java.math.BigDecimal;
import java.util.UUID;

public record VariantResponse(
    UUID id,
    String sizeLabel,
    BigDecimal price,
    boolean available
) {
    public static VariantResponse from(MenuItemVariant v) {
        return new VariantResponse(v.getId(), v.getSizeLabel(), v.getPrice(), v.isAvailable());
    }
}
