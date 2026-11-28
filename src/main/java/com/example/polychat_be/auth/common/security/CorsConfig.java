package com.example.polychat_be.auth.common.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class CorsConfig {

    @Bean
    public UrlBasedCorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration = new CorsConfiguration();

        // 화이트리스트 적용
        configuration.setAllowedOrigins(
                CorsWhitelist.ALLOWED_ORIGINS
        );

        // HTTP 메서드
        configuration.setAllowedMethods(List.of(
                "GET",
                "POST",
                "PUT",
                "PATCH",
                "DELETE",
                "OPTIONS"
        ));

        // HTTP 헤더
        configuration.setAllowedHeaders(List.of("*"));

        // JWT를 Authorization 헤더로 전달하는 경우
        // 쿠키 인증이 없다면 false
        configuration.setAllowCredentials(false);

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();

        // ** 현재 전부 허용즁
        source.registerCorsConfiguration(
                "/api/**",
                configuration
        );

        return source;
    }
}