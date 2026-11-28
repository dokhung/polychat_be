package com.example.polychat_be.auth.common.service;

import com.example.polychat_be.auth.common.entity.UserEntity;
import com.example.polychat_be.auth.refreshtoken.repository.RefreshTokenRepository;
import com.example.polychat_be.auth.common.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class AccountService {
    private final UserRepository users;
    private final RefreshTokenRepository refreshTokens;

    @Transactional
    public void delete(UserEntity user) {
        refreshTokens.deleteAllByUser(user);
        users.delete(user);
    }

    public UserEntity requireUser(String email) {
        return users.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));
    }
}
