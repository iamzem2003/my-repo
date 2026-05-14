package com.example.authredis.auth;

public record AuthResponse(
        String message,
        Long userId,
        String name,
        String email
) {
}
