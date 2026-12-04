package com.example.hms.dto;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class PatientDtoTest {

    private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

    @Test
    void constructorAndAccessorsPreservePatientApiFields() {
        LocalDate dateOfBirth = LocalDate.of(1988, 3, 10);
        PatientDto dto = new PatientDto(4L, "Morgan Patient", "morgan@example.com",
                "1234567890", dateOfBirth, "Other", "5 Oak Avenue");

        assertThat(dto.getId()).isEqualTo(4L);
        assertThat(dto.getName()).isEqualTo("Morgan Patient");
        assertThat(dto.getEmail()).isEqualTo("morgan@example.com");
        assertThat(dto.getPhone()).isEqualTo("1234567890");
        assertThat(dto.getDateOfBirth()).isEqualTo(dateOfBirth);
        assertThat(dto.getGender()).isEqualTo("Other");
        assertThat(dto.getAddress()).isEqualTo("5 Oak Avenue");
    }

    @Test
    void validatesEmailPhoneAndPastDateOfBirth() {
        PatientDto dto = validPatient();
        dto.setEmail("invalid");
        dto.setPhone("123");
        dto.setDateOfBirth(LocalDate.now().plusDays(1));

        assertThat(validator.validate(dto))
                .extracting(violation -> violation.getPropertyPath().toString())
                .contains("email", "phone", "dateOfBirth");
    }

    private PatientDto validPatient() {
        return new PatientDto(null, "Morgan Patient", "morgan@example.com",
                "1234567890", LocalDate.of(1988, 3, 10), "Other", "5 Oak Avenue");
    }
}
