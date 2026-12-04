# Hospital-Management-System-Spring

# UC2 – User Authentication and JWT

## Objective
Implement secure user registration and login using Spring Security and JWT.

## Features Implemented
- User registration and login endpoints.
- BCrypt password encoding and PATIENT role assignment for public registrations.
- JWT generation and validation with stateless request authentication.
- Public authentication endpoints and protected patient endpoints.
- User details lookup and API validation error handling.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/auth/register | Register a user |
| POST | /api/auth/login | Authenticate a user |

## Main Files
- config/JwtAuthenticationFilter.java
- config/JwtService.java
- config/SecurityConfig.java
- controller/AuthController.java
- controller/PatientController.java
- dto/AuthRequest.java
- dto/AuthResponse.java
- dto/RegisterRequest.java
- exception/GlobalExceptionHandler.java
- exception/UserAlreadyExistsException.java
- service/AuthService.java
- service/CustomUserDetailsService.java

## Test Files
- src/test/java/com/example/hms/config/JwtAuthenticationFilterTest.java
- src/test/java/com/example/hms/config/JwtServiceTest.java
- src/test/java/com/example/hms/config/SecurityConfigTest.java
- src/test/java/com/example/hms/controller/AuthControllerTest.java
- src/test/java/com/example/hms/controller/PatientControllerTest.java
- src/test/java/com/example/hms/dto/AuthRequestTest.java
- src/test/java/com/example/hms/dto/AuthResponseTest.java
- src/test/java/com/example/hms/dto/RegisterRequestTest.java
- src/test/java/com/example/hms/exception/GlobalExceptionHandlerTest.java
- src/test/java/com/example/hms/exception/UserAlreadyExistsExceptionTest.java
- src/test/java/com/example/hms/service/AuthServiceTest.java
- src/test/java/com/example/hms/service/CustomUserDetailsServiceTest.java

## Outcome
Authentication endpoints and JWT-based access protection are implemented and tested.
