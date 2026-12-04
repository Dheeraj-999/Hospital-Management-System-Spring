package com.example.hms.entity;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class PatientTest {

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void persistsPatientDetails() {
        Patient patient = new Patient();
        patient.setName("Jordan Patient");
        patient.setEmail("jordan@example.com");
        patient.setPhone("1234567890");
        patient.setDateOfBirth(LocalDate.of(1990, 5, 20));
        patient.setGender("Other");
        patient.setAddress("12 Main Street");

        entityManager.persistAndFlush(patient);
        Long id = patient.getId();
        entityManager.clear();

        Patient persisted = entityManager.find(Patient.class, id);
        assertThat(persisted.getName()).isEqualTo("Jordan Patient");
        assertThat(persisted.getEmail()).isEqualTo("jordan@example.com");
        assertThat(persisted.getPhone()).isEqualTo("1234567890");
        assertThat(persisted.getDateOfBirth()).isEqualTo(LocalDate.of(1990, 5, 20));
        assertThat(persisted.getGender()).isEqualTo("Other");
        assertThat(persisted.getAddress()).isEqualTo("12 Main Street");
    }
}
