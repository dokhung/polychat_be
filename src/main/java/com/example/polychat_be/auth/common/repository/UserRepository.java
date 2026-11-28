package com.example.polychat_be.auth.common.repository;

import com.example.polychat_be.auth.common.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByEmailIgnoreCase(String email);

    // 이메일 중복
    boolean existsByEmailIgnoreCase(String email);
}
