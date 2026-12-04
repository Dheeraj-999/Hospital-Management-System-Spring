package com.example.hms.exception;

import com.example.hms.dto.AuthRequest;
import org.junit.jupiter.api.Test;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.lang.reflect.Method;

import static org.assertj.core.api.Assertions.assertThat;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void mapsValidationErrorsToBadRequest() throws Exception {
        Method method = TestEndpoint.class.getMethod("submit", AuthRequest.class);
        BeanPropertyBindingResult bindingResult =
                new BeanPropertyBindingResult(new AuthRequest(), "authRequest");
        bindingResult.addError(new FieldError("authRequest", "email", "Email is required"));
        MethodArgumentNotValidException exception =
                new MethodArgumentNotValidException(new MethodParameter(method, 0), bindingResult);

        var response = handler.handleValidationErrors(exception);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody()).containsEntry("email", "Email is required");
    }

    @Test
    void mapsMissingResourcesToNotFound() {
        var response = handler.handleNotFound(
                new ResourceNotFoundException("Patient not found with ID: 42"));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getBody()).containsEntry("message", "Patient not found with ID: 42");
    }

    @Test
    void mapsUnknownErrorsToGenericServerError() {
        var response = handler.handleGeneralException(new IllegalStateException("private detail"));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
        assertThat(response.getBody()).containsEntry("message", "An unexpected error occurred");
        assertThat(response.getBody()).doesNotContainValue("private detail");
    }

    public static class TestEndpoint {
        public void submit(AuthRequest request) {
        }
    }
}
