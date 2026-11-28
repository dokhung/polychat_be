package com.example.polychat_be.auth.common.security;

import java.util.List;

public final class CorsWhitelist {

    private CorsWhitelist() {
    }

    public static final List<String> ALLOWED_ORIGINS = List.of(
            "http://localhost:3000",
            "http://localhost:5173"
    );
}