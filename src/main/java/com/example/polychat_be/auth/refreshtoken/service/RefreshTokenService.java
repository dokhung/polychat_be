package com.example.polychat_be.auth.refreshtoken.service;

import com.example.polychat_be.auth.refreshtoken.dto.response.TokenResponseDTO;
import com.example.polychat_be.auth.refreshtoken.entity.RefreshTokenEntity;
import com.example.polychat_be.auth.common.entity.UserEntity;
import com.example.polychat_be.auth.refreshtoken.repository.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.HexFormat;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {
    private final RefreshTokenRepository refreshTokens;
    private final JwtService jwt;

    @Transactional
    public TokenResponseDTO refresh(String token) {
        if (!jwt.isValid(token) || !jwt.isRefresh(token)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "유효하지 않은 리프레시 토큰입니다.");
        }

        RefreshTokenEntity saved = refreshTokens.findByTokenHash(hash(token))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "세션이 만료되었습니다."));
        if (saved.isRevoked() || saved.getExpiresAt().isBefore(Instant.now())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "세션이 만료되었습니다.");
        }
        saved.setRevoked(true);
        return issue(saved.getUser());
    }

    @Transactional
    public void logout(String token) {
        if (token != null) {
            refreshTokens.findByTokenHash(hash(token)).ifPresent(refreshToken -> refreshToken.setRevoked(true));
        }
    }

    @Transactional
    public TokenResponseDTO issue(UserEntity user) {
        String refresh = jwt.createRefreshToken(user);
        RefreshTokenEntity refreshToken = RefreshTokenEntity.builder()
                .user(user)
                .tokenHash(hash(refresh))
                .expiresAt(Instant.now().plusMillis(604800000))
                .revoked(false)
                .build();
        refreshTokens.save(refreshToken);
        return new TokenResponseDTO(jwt.createAccessToken(user), refresh, jwt.getAccessExpiration() / 1000);
    }

    private String hash(String value) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256")
                    .digest(value.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (Exception exception) {
            throw new IllegalStateException("토큰 해시에 실패했습니다.", exception);
        }
    }
}
