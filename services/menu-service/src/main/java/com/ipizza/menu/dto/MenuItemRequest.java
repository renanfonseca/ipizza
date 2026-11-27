package com.ipizza.menu.dto;

import com.ipizza.menu.model.ItemCategory;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record MenuItemRequest(
    @NotBlank String name,
    @NotBlank String description,
    @NotNull ItemCategory category,
    @NotEmpty @Valid List<VariantRequest> variants
) {}
