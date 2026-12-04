package com.example.hms.config;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Base64;

import static org.assertj.core.api.Assertions.assertThat;

class JwtServiceTest {

    private JwtService jwtService;

    @BeforeEach
    void setUp() {
        jwtService = new JwtService();
        ReflectionTestUtils.setField(jwtService, "secret",
                Base64.getEncoder().encodeToString(
                        "0123456789abcdef0123456789abcdef".getBytes()));
        ReflectionTestUtils.setField(jwtService, "expiration", 60_000L);
    }

    @Test
    void generatedTokenContainsEmailAndIsValidForThatEmail() {
        String token = jwtService.generateToken("user@example.com");

        assertThat(jwtService.extractEmail(token)).isEqualTo("user@example.com");
        assertThat(jwtService.isTokenValid(token, "user@example.com")).isTrue();
        assertThat(jwtService.isTokenValid(token, "other@example.com")).isFalse();
    }

    @Test
    void rejectsMalformedToken() {
        assertThat(jwtService.isTokenValid("not-a-jwt", "user@example.com")).isFalse();
    }
}
