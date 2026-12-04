# Hospital-Management-System-Spring

# UC5 – Input Validation and Exception Handling

## Objective
Validate patient input and return consistent errors for invalid or missing resources.

## Features Implemented
- Bean validation for patient name, email, phone number, and date of birth.
- Validation on patient create and update requests.
- ResourceNotFoundException for missing patient records.
- Centralized HTTP 400 validation and HTTP 404 not-found responses.

## Main Files
- dto/PatientDto.java
- exception/ResourceNotFoundException.java
- exception/GlobalExceptionHandler.java
- service/PatientService.java
- controller/PatientController.java

## Test Files
- src/test/java/com/example/hms/dto/PatientDtoTest.java
- src/test/java/com/example/hms/exception/ResourceNotFoundExceptionTest.java
- src/test/java/com/example/hms/exception/GlobalExceptionHandlerTest.java
- src/test/java/com/example/hms/service/PatientServiceTest.java
- src/test/java/com/example/hms/controller/PatientControllerTest.java

## Outcome
Invalid patient input and missing resources produce predictable client error responses.
