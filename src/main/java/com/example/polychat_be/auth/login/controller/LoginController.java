package com.example.polychat_be.auth.login.controller;

import com.example.polychat_be.auth.login.dto.request.LoginRequestDTO;
import com.example.polychat_be.auth.refreshtoken.dto.response.TokenResponseDTO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.example.polychat_be.auth.login.service.LoginService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class LoginController {
    private final LoginService loginService;

    @PostMapping("/login")
    public TokenResponseDTO login(@Valid @RequestBody LoginRequestDTO request) {
        return loginService.login(request);
    }
}
