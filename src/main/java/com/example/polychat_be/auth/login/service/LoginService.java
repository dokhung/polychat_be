package com.example.polychat_be.auth.login.service;

import com.example.polychat_be.auth.login.dto.request.LoginRequestDTO;
import com.example.polychat_be.auth.refreshtoken.dto.response.TokenResponseDTO;
import com.example.polychat_be.auth.common.entity.UserEntity;
import com.example.polychat_be.auth.common.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.example.polychat_be.auth.refreshtoken.service.RefreshTokenService;

@Slf4j
@Service
@RequiredArgsConstructor
public class LoginService {

    // 유저 레포지토리
    private final UserRepository userRepository;

    private final PasswordEncoder encoder;

    // 토큰 서비스
    private final RefreshTokenService tokens;

    // 로그인 로직
    @Transactional
    public TokenResponseDTO login(LoginRequestDTO request) {
        UserEntity user = userRepository.findByEmailIgnoreCase(request.email().trim())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "이메일 또는 비밀번호가 올바르지 않습니다."));
        if (!encoder.matches(request.password(), user.getPasswordHash())) {
            log.info("Login Service.login = Error");
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "이메일 또는 비밀번호가 올바르지 않습니다.");
        }
        log.info("LoginService.Login = ok ");
        return tokens.issue(user);
    }
}
