package com.example.hms.dto;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AuthResponseTest {

    @Test
    void exposesBearerTokenAndAuthenticatedUserDetails() {
        AuthResponse response = new AuthResponse("signed-token", "user@example.com", "PATIENT");

        assertThat(response.getToken()).isEqualTo("signed-token");
        assertThat(response.getTokenType()).isEqualTo("Bearer");
        assertThat(response.getEmail()).isEqualTo("user@example.com");
        assertThat(response.getRole()).isEqualTo("PATIENT");
    }
}
