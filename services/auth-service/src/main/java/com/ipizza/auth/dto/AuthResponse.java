package com.ipizza.auth.dto;

public record AuthResponse(
    String accessToken,
    String tokenType,
    long expiresIn
) {}
