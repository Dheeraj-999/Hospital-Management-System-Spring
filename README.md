# Hospital-Management-System-Spring

# UC4 – Patient DTO Implementation

## Objective
Separate API request and response data from persistence entities.

## Features Implemented
- PatientDto as the API representation of patient data.
- PatientMapper conversions between PatientDto and Patient.
- PatientService and PatientController use DTOs rather than exposing entities.

## Main Files
- dto/PatientDto.java
- service/PatientMapper.java
- service/PatientService.java
- controller/PatientController.java

## Test Files
- src/test/java/com/example/hms/dto/PatientDtoTest.java
- src/test/java/com/example/hms/service/PatientMapperTest.java
- src/test/java/com/example/hms/service/PatientServiceTest.java
- src/test/java/com/example/hms/controller/PatientControllerTest.java

## Outcome
Patient API operations exchange DTOs and keep persistence entities separate.
