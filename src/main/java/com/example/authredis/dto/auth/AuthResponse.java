package com.example.authredis.dto.auth;

public record AuthResponse(
        String message,
        Long userId,
        String name,
        String email
) {
}
