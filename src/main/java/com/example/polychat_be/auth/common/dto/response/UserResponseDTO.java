package com.example.polychat_be.auth.common.dto.response;

import com.example.polychat_be.auth.common.entity.UserEntity;

import java.time.Instant;

public record UserResponseDTO(Long id, String email, Instant createdAt) {
    public static UserResponseDTO from(UserEntity user) {
        return new UserResponseDTO(user.getId(), user.getEmail(), user.getCreatedAt());
    }
}
