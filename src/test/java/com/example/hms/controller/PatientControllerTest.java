package com.example.hms.controller;

import com.example.hms.dto.PatientDto;
import com.example.hms.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class PatientControllerTest {

    private final PatientService patientService = mock(PatientService.class);
    private final PatientController controller = new PatientController(patientService);

    @Test
    void createsAndReadsPatients() {
        PatientDto patient = new PatientDto();
        patient.setId(7L);
        when(patientService.addPatient(patient)).thenReturn(patient);
        when(patientService.getAllPatients()).thenReturn(List.of(patient));
        when(patientService.getPatientById(7L)).thenReturn(patient);

        assertThat(controller.addPatient(patient).getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(controller.getAllPatients().getBody()).containsExactly(patient);
        assertThat(controller.getPatientById(7L).getBody()).isSameAs(patient);
    }

    @Test
    void updatesAndDeletesPatients() {
        PatientDto patient = new PatientDto();
        when(patientService.updatePatient(7L, patient)).thenReturn(patient);

        assertThat(controller.updatePatient(7L, patient).getBody()).isSameAs(patient);
        assertThat(controller.deletePatient(7L).getBody()).isEqualTo("Patient deleted successfully");
        verify(patientService).deletePatient(7L);
    }
}
