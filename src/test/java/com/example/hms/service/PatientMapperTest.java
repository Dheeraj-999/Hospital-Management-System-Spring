package com.example.hms.service;

import com.example.hms.dto.PatientDto;
import com.example.hms.entity.Patient;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class PatientMapperTest {

    private final PatientMapper mapper = new PatientMapper();

    @Test
    void mapsDtoFieldsToEntity() {
        LocalDate dateOfBirth = LocalDate.of(1992, 8, 15);
        PatientDto dto = new PatientDto(3L, "Jamie Patient", "jamie@example.com",
                "1234567890", dateOfBirth, "Female", "8 Pine Road");

        Patient entity = mapper.toEntity(dto);

        assertThat(entity.getId()).isEqualTo(3L);
        assertThat(entity.getName()).isEqualTo(dto.getName());
        assertThat(entity.getEmail()).isEqualTo(dto.getEmail());
        assertThat(entity.getPhone()).isEqualTo(dto.getPhone());
        assertThat(entity.getDateOfBirth()).isEqualTo(dateOfBirth);
        assertThat(entity.getGender()).isEqualTo(dto.getGender());
        assertThat(entity.getAddress()).isEqualTo(dto.getAddress());
    }

    @Test
    void mapsEntityFieldsToDto() {
        LocalDate dateOfBirth = LocalDate.of(1992, 8, 15);
        Patient entity = new Patient();
        entity.setId(3L);
        entity.setName("Jamie Patient");
        entity.setEmail("jamie@example.com");
        entity.setPhone("1234567890");
        entity.setDateOfBirth(dateOfBirth);
        entity.setGender("Female");
        entity.setAddress("8 Pine Road");

        PatientDto dto = mapper.toDto(entity);

        assertThat(dto.getId()).isEqualTo(3L);
        assertThat(dto.getName()).isEqualTo(entity.getName());
        assertThat(dto.getEmail()).isEqualTo(entity.getEmail());
        assertThat(dto.getPhone()).isEqualTo(entity.getPhone());
        assertThat(dto.getDateOfBirth()).isEqualTo(dateOfBirth);
        assertThat(dto.getGender()).isEqualTo(entity.getGender());
        assertThat(dto.getAddress()).isEqualTo(entity.getAddress());
    }
}
