package com.example.polychat_be.auth.common.controller;

import com.example.polychat_be.auth.common.dto.response.UserResponseDTO;
import com.example.polychat_be.auth.common.entity.UserEntity;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import com.example.polychat_be.auth.common.service.AccountService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;

    @DeleteMapping("/me")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@AuthenticationPrincipal UserEntity user) {
        accountService.delete(user);
    }

    @GetMapping("/me")
    public UserResponseDTO me(@AuthenticationPrincipal UserEntity user) {
        return UserResponseDTO.from(user);
    }
}
