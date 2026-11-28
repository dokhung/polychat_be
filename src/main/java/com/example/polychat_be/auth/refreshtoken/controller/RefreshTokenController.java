package com.example.polychat_be.auth.refreshtoken.controller;

import com.example.polychat_be.auth.refreshtoken.dto.request.RefreshTokenRequestDTO;
import com.example.polychat_be.auth.refreshtoken.dto.response.TokenResponseDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.example.polychat_be.auth.refreshtoken.service.RefreshTokenService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class RefreshTokenController {
    private final RefreshTokenService refreshTokenService;

    @PostMapping("/refresh")
    public TokenResponseDTO refresh(@Valid @RequestBody RefreshTokenRequestDTO request) {
        return refreshTokenService.refresh(request.refreshToken());
    }

    @PostMapping("/logout")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void logout(@RequestBody(required = false) RefreshTokenRequestDTO request) {
        if (request != null) refreshTokenService.logout(request.refreshToken());
    }
}
