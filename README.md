# Hospital-Management-System-Spring

# UC6 – Final Integration and Security Verification

## Objective
Verify the integrated registration, JWT security, patient CRUD, validation, and error handling flows.

## Verification Scenarios
- Register and log in a user.
- Reject protected API requests with missing or invalid JWTs.
- Allow authenticated patient create, read, update, and delete operations.
- Return HTTP 400 for invalid patient data and HTTP 404 for missing patients.

## Test File
- src/test/java/com/example/hms/integration/HospitalManagementIntegrationTest.java

## Build Commands

```powershell
mvn clean test
mvn clean package
```

## Outcome
The end-to-end API flows and their expected security and error responses are verified.
