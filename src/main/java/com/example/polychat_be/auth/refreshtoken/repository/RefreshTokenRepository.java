package com.example.polychat_be.auth.refreshtoken.repository;

import com.example.polychat_be.auth.refreshtoken.entity.RefreshTokenEntity;
import com.example.polychat_be.auth.common.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshTokenEntity, Long> {
    Optional<RefreshTokenEntity> findByTokenHash(String tokenHash);

    void deleteAllByUser(UserEntity user);
}
