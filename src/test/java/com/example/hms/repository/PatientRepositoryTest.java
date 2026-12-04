package com.example.hms.repository;

import com.example.hms.entity.Patient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class PatientRepositoryTest {

    @Autowired
    private PatientRepository patientRepository;

    @Test
    void savesAndFindsPatientById() {
        Patient patient = new Patient();
        patient.setName("Taylor Patient");
        patient.setEmail("taylor@example.com");
        patient.setPhone("1234567890");
        Patient saved = patientRepository.saveAndFlush(patient);

        assertThat(patientRepository.findById(saved.getId()))
                .isPresent()
                .get()
                .extracting(Patient::getEmail)
                .isEqualTo("taylor@example.com");
    }

    @Test
    void returnsAllPersistedPatients() {
        Patient patient = new Patient();
        patient.setName("Casey Patient");
        patient.setEmail("casey@example.com");
        patient.setPhone("1234567890");
        patientRepository.saveAndFlush(patient);

        assertThat(patientRepository.findAll())
                .extracting(Patient::getEmail)
                .containsExactly("casey@example.com");
    }
}
