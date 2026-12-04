package com.example.hms.dto;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AuthRequestTest {

    private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

    @Test
    void rejectsMissingOrMalformedCredentials() {
        AuthRequest request = new AuthRequest();
        assertThat(validator.validate(request)).hasSize(2);

        request.setEmail("not-an-email");
        request.setPassword("secret");
        assertThat(validator.validate(request)).hasSize(1);
    }

    @Test
    void acceptsValidCredentials() {
        AuthRequest request = new AuthRequest();
        request.setEmail("user@example.com");
        request.setPassword("secret");

        assertThat(validator.validate(request)).isEmpty();
    }
}
