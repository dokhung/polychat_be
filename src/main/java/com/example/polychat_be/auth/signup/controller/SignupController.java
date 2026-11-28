package com.example.polychat_be.auth.signup.controller;

import com.example.polychat_be.auth.signup.dto.request.SignupRequestDTO;
import com.example.polychat_be.auth.refreshtoken.dto.response.TokenResponseDTO;
import com.example.polychat_be.auth.signup.dto.response.EmailAvailabilityResponseDTO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.example.polychat_be.auth.signup.service.SignupService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class SignupController {
    private final SignupService signupService;

    // 이메일 중복 확인
    @GetMapping("/email-availability")
    public EmailAvailabilityResponseDTO checkEmail(@RequestParam String email) {
        return signupService.checkEmail(email);
    }

    // 회원가입
    @PostMapping("/signup")
    public TokenResponseDTO signup(@Valid @RequestBody SignupRequestDTO request) {
        return signupService.signup(request);
    }
}
