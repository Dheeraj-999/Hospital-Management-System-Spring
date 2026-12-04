package com.example.hms.controller;

import com.example.hms.dto.AuthRequest;
import com.example.hms.dto.AuthResponse;
import com.example.hms.dto.RegisterRequest;
import com.example.hms.entity.Role;
import com.example.hms.entity.User;
import com.example.hms.service.AuthService;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class AuthControllerTest {

    private final AuthService authService = mock(AuthService.class);
    private final AuthController controller = new AuthController(authService);

    @Test
    void registrationReturnsCreatedWithoutExposingPassword() {
        RegisterRequest request = new RegisterRequest();
        User user = new User();
        user.setEmail("patient@example.com");
        user.setPassword("encoded-secret");
        user.setRole(Role.PATIENT);
        when(authService.register(request)).thenReturn(user);

        var response = controller.register(request);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).containsEntry("email", "patient@example.com")
                .containsEntry("role", "PATIENT")
                .doesNotContainKey("password");
    }

    @Test
    void loginReturnsAuthenticationResponse() {
        AuthRequest request = new AuthRequest();
        AuthResponse expected = new AuthResponse("token", "patient@example.com", "PATIENT");
        when(authService.login(request)).thenReturn(expected);

        var response = controller.login(request);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isSameAs(expected);
    }
}
