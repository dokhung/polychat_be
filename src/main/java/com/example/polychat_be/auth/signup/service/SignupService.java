package com.example.polychat_be.auth.signup.service;

import com.example.polychat_be.auth.signup.dto.request.SignupRequestDTO;
import com.example.polychat_be.auth.refreshtoken.dto.response.TokenResponseDTO;
import com.example.polychat_be.auth.signup.dto.response.EmailAvailabilityResponseDTO;
import com.example.polychat_be.auth.common.entity.UserEntity;
import com.example.polychat_be.auth.common.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.example.polychat_be.auth.refreshtoken.service.RefreshTokenService;

@Service
@RequiredArgsConstructor
public class SignupService {
    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final RefreshTokenService tokens;

    @Transactional
    public TokenResponseDTO signup(SignupRequestDTO request) {
        String email = request.email().trim().toLowerCase();
        if (users.existsByEmailIgnoreCase(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "이미 가입된 이메일입니다.");
        }

        String secondaryPassword = blankToNull(request.secondaryPassword());
        UserEntity user = UserEntity.builder()
                .email(email)
                .passwordHash(encoder.encode(request.password()))
                .secondaryPasswordHash(secondaryPassword == null ? null : encoder.encode(secondaryPassword))
                .build();
        users.save(user);
        return tokens.issue(user);
    }

    @Transactional(readOnly = true)
    public EmailAvailabilityResponseDTO checkEmail(String email) {
        String normalizedEmail = email.trim().toLowerCase();
        boolean available = !users.existsByEmailIgnoreCase(normalizedEmail);
        String message = available ? "사용 가능한 이메일입니다." : "이미 가입된 이메일입니다.";
        return new EmailAvailabilityResponseDTO(available, message);
    }

    private String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value;
    }
}
