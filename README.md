# Hospital-Management-System-Spring

# UC1 – User and Role Management

## Objective
To establish the basic user structure and role management functionality for the Hospital Management System.

## Features Implemented
- Created the User entity.
- Created the Role enum.
- Defined ADMIN and PATIENT roles.
- Added user properties: ID, name, email, password, and role.
- Created UserRepository.
- Implemented finding users by email.
- Implemented checking whether an email already exists.

## Technologies Used
- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- Maven

## Main Files
- entity/User.java
- entity/Role.java
- repository/UserRepository.java

## Test Files
- src/test/java/com/example/hms/entity/UserTest.java
- src/test/java/com/example/hms/entity/RoleTest.java
- src/test/java/com/example/hms/repository/UserRepositoryTest.java

## Concepts Learned
- Java enums
- JPA entities
- Repository interfaces
- Database mapping
- Spring Data JPA

## Outcome
The basic user and role management foundation was established for the authentication module.

# UC2 – User Authentication and JWT

## Objective
Implement secure registration and login using Spring Security and JWT.

## Features Implemented
- User registration and login endpoints.
- BCrypt password encoding and PATIENT role assignment for public registrations.
- JWT generation and validation with stateless request authentication.
- Public authentication endpoints and protected patient endpoints.
- User details lookup and API validation error handling.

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
