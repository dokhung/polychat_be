package com.example.polychat_be.auth.refreshtoken.dto.response;

public record TokenResponseDTO(
        String accessToken,
        String refreshToken,
        long expiresIn
) {
}
