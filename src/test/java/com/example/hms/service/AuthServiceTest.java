package com.example.hms.service;

import com.example.hms.config.JwtService;
import com.example.hms.dto.AuthRequest;
import com.example.hms.dto.RegisterRequest;
import com.example.hms.entity.Role;
import com.example.hms.entity.User;
import com.example.hms.exception.UserAlreadyExistsException;
import com.example.hms.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    private final UserRepository userRepository = mock(UserRepository.class);
    private final PasswordEncoder passwordEncoder = mock(PasswordEncoder.class);
    private final AuthenticationManager authenticationManager = mock(AuthenticationManager.class);
    private final JwtService jwtService = mock(JwtService.class);
    private final AuthService authService =
            new AuthService(userRepository, passwordEncoder, authenticationManager, jwtService);

    @Test
    void registersPatientWithEncodedPassword() {
        RegisterRequest request = new RegisterRequest();
        request.setName("Pat Patient");
        request.setEmail("patient@example.com");
        request.setPassword("plain-password");
        when(userRepository.existsByEmail(request.getEmail())).thenReturn(false);
        when(passwordEncoder.encode("plain-password")).thenReturn("encoded-password");
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        User registered = authService.register(request);

        assertThat(registered.getRole()).isEqualTo(Role.PATIENT);
        assertThat(registered.getPassword()).isEqualTo("encoded-password");
    }

    @Test
    void rejectsDuplicateRegistration() {
        RegisterRequest request = new RegisterRequest();
        request.setEmail("taken@example.com");
        when(userRepository.existsByEmail(request.getEmail())).thenReturn(true);

        assertThatThrownBy(() -> authService.register(request))
                .isInstanceOf(UserAlreadyExistsException.class);
        verify(userRepository, never()).save(any());
    }

    @Test
    void authenticatesCredentialsAndReturnsJwt() {
        AuthRequest request = new AuthRequest();
        request.setEmail("admin@example.com");
        request.setPassword("password");
        User user = new User();
        user.setEmail(request.getEmail());
        user.setRole(Role.ADMIN);
        when(userRepository.findByEmail(request.getEmail())).thenReturn(Optional.of(user));
        when(jwtService.generateToken(request.getEmail())).thenReturn("signed-token");

        var response = authService.login(request);

        verify(authenticationManager).authenticate(any(UsernamePasswordAuthenticationToken.class));
        assertThat(response.getToken()).isEqualTo("signed-token");
        assertThat(response.getRole()).isEqualTo("ADMIN");
    }
}
