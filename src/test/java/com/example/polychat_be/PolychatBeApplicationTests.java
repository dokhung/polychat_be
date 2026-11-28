package com.example.polychat_be;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.example.polychat_be.auth.signup.service.SignupService;
import com.example.polychat_be.auth.signup.dto.request.SignupRequestDTO;
import com.example.polychat_be.auth.login.service.LoginService;
import com.example.polychat_be.auth.login.dto.request.LoginRequestDTO;
import com.example.polychat_be.auth.refreshtoken.service.RefreshTokenService;
import com.example.polychat_be.auth.common.entity.UserEntity;
import com.example.polychat_be.auth.common.repository.UserRepository;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:polychat-test;MODE=PostgreSQL;DB_CLOSE_DELAY=-1",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "app.jwt.secret=polychat-fixed-test-secret-with-at-least-32-bytes"
})
class PolychatBeApplicationTests {
    @Autowired SignupService signup;
    @Autowired LoginService login;
    @Autowired RefreshTokenService tokens;
    @Autowired UserRepository users;
    @Autowired PasswordEncoder encoder;

    @Test
    void contextLoads() {
    }

    @Test
    @Transactional
    void signupIssuesTokensAndRejectsDuplicateEmail() {
        var request = new SignupRequestDTO("signup@example.com", "password123", "");
        var response = signup.signup(request);
        assertNotNull(response.accessToken());
        assertNotNull(response.refreshToken());
        assertFalse(signup.checkEmail(request.email()).available());
        assertEquals(409, assertThrows(ResponseStatusException.class, () -> signup.signup(request)).getStatusCode().value());
    }

    @Test
    @Transactional
    void loginIssuesTokensAndLogoutRevokesRefreshToken() {
        users.save(UserEntity.builder().email("login@example.com").passwordHash(encoder.encode("password123")).build());
        var response = login.login(new LoginRequestDTO("login@example.com", "password123"));
        assertNotNull(response.accessToken());
        tokens.logout(response.refreshToken());
        assertEquals(401, assertThrows(ResponseStatusException.class, () -> tokens.refresh(response.refreshToken())).getStatusCode().value());
    }

    @Test
    @Transactional
    void loginAndRefreshRejectInvalidCredentials() {
        assertEquals(401, assertThrows(ResponseStatusException.class, () -> login.login(new LoginRequestDTO("unknown@example.com", "wrong"))).getStatusCode().value());
        assertEquals(401, assertThrows(ResponseStatusException.class, () -> tokens.refresh("invalid-token")).getStatusCode().value());
    }
}
