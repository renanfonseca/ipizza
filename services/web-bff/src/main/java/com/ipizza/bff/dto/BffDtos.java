package com.ipizza.bff.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class BffDtos {
    public record LoginRequest(String email, String password) {}
    public record RegisterRequest(String name, String email, String password) {}
    public record TokenResponse(String accessToken, String tokenType, long expiresIn) {}
    public record AuthStatusResponse(boolean authenticated, String email) {}

    public record VariantResponse(UUID id, String sizeLabel, BigDecimal price, boolean available) {}
    public record MenuItemResponse(UUID id, String name, String description, String category, boolean available, List<VariantResponse> variants) {}
    public record HomeMenuResponse(List<MenuItemResponse> pizzas, List<MenuItemResponse> drinks, List<MenuItemResponse> others) {}
}
