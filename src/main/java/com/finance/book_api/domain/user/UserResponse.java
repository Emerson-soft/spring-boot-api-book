package com.finance.book_api.domain.user;

import java.time.LocalDateTime;

public record UserResponse(
    Long id,
    String email,
    String name,
    LocalDateTime createdAt,
    String role
) {
    public static UserResponse from(User user) {
        return new UserResponse(
            user.getId(),
            user.getEmail(),
            user.getName(),
            user.getCreatedAt(),
            user.getRole()
        );
    }
}