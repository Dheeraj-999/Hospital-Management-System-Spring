package com.example.hms.dto;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RegisterRequestTest {

    private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

    @Test
    void rejectsBlankFieldsInvalidEmailAndShortPassword() {
        RegisterRequest request = new RegisterRequest();
        assertThat(validator.validate(request)).hasSize(3);

        request.setName("Pat");
        request.setEmail("invalid");
        request.setPassword("short");
        assertThat(validator.validate(request)).hasSize(2);
    }

    @Test
    void acceptsValidRegistrationDetails() {
        RegisterRequest request = new RegisterRequest();
        request.setName("Pat Patient");
        request.setEmail("patient@example.com");
        request.setPassword("long-enough-password");

        assertThat(validator.validate(request)).isEmpty();
    }
}
