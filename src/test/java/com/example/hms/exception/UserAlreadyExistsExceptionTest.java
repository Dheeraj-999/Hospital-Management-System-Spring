package com.example.hms.exception;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class UserAlreadyExistsExceptionTest {

    @Test
    void retainsRegistrationConflictMessage() {
        UserAlreadyExistsException exception =
                new UserAlreadyExistsException("Email is already registered");

        assertThat(exception).hasMessage("Email is already registered");
    }
}
