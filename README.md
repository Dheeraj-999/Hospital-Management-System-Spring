# Hospital-Management-System-Spring

# UC3 – Patient Management CRUD

## Objective
Implement patient record management through secured REST APIs.

## Features Implemented
- Patient entity and repository.
- Service operations to add, retrieve, update, and delete patient records.
- Patient REST endpoints protected by JWT authentication.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/patients | Add a patient |
| GET | /api/patients | Retrieve all patients |
| GET | /api/patients/{id} | Retrieve a patient |
| PUT | /api/patients/{id} | Update a patient |
| DELETE | /api/patients/{id} | Delete a patient |

## Main Files
- entity/Patient.java
- repository/PatientRepository.java
- service/PatientService.java
- controller/PatientController.java

## Test Files
- src/test/java/com/example/hms/entity/PatientTest.java
- src/test/java/com/example/hms/repository/PatientRepositoryTest.java
- src/test/java/com/example/hms/service/PatientServiceTest.java
- src/test/java/com/example/hms/controller/PatientControllerTest.java

## Outcome
Patient CRUD operations are available through the authenticated API.
