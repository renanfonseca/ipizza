package com.ipizza.menu.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record VariantRequest(
    @NotBlank String sizeLabel,
    @NotNull @Positive BigDecimal price
) {}
