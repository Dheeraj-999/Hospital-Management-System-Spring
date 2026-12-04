package com.example.hms.exception;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ResourceNotFoundExceptionTest {

    @Test
    void retainsResourceIdentifierInMessage() {
        ResourceNotFoundException exception =
                new ResourceNotFoundException("Patient not found with ID: 42");

        assertThat(exception).hasMessage("Patient not found with ID: 42");
    }
}
