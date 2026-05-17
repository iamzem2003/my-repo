package com.example.authredis.dto.user;

import com.example.authredis.model.User;
import java.io.Serializable;
import java.time.Instant;

public record UserResponse(
        Long id,
        String name,
        String email,
        Instant createdAt
) implements Serializable {

    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getCreatedAt());
    }
}
