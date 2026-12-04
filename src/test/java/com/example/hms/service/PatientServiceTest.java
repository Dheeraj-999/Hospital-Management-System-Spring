package com.example.hms.service;

import com.example.hms.dto.PatientDto;
import com.example.hms.entity.Patient;
import com.example.hms.exception.ResourceNotFoundException;
import com.example.hms.repository.PatientRepository;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class PatientServiceTest {

    private final PatientRepository repository = mock(PatientRepository.class);
    private final PatientMapper mapper = mock(PatientMapper.class);
    private final PatientService service = new PatientService(repository, mapper);

    @Test
    void addPatientClearsClientIdBeforeSaving() {
        PatientDto request = new PatientDto();
        request.setId(99L);
        Patient entity = new Patient();
        entity.setId(99L);
        PatientDto response = new PatientDto();
        when(mapper.toEntity(request)).thenReturn(entity);
        when(repository.save(entity)).thenAnswer(invocation -> {
            Patient saved = invocation.getArgument(0);
            saved.setId(1L);
            return saved;
        });
        when(mapper.toDto(entity)).thenReturn(response);

        assertThat(service.addPatient(request)).isSameAs(response);
        assertThat(entity.getId()).isEqualTo(1L);
        verify(repository).save(entity);
    }

    @Test
    void retrievesPatientsAndMapsEachResult() {
        Patient entity = new Patient();
        PatientDto dto = new PatientDto();
        when(repository.findAll()).thenReturn(List.of(entity));
        when(mapper.toDto(entity)).thenReturn(dto);

        assertThat(service.getAllPatients()).containsExactly(dto);
    }

    @Test
    void throwsNotFoundForUnknownPatient() {
        when(repository.findById(42L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getPatientById(42L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Patient not found with ID: 42");
    }

    @Test
    void throwsNotFoundWhenUpdatingOrDeletingUnknownPatient() {
        when(repository.findById(42L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.updatePatient(42L, new PatientDto()))
                .isInstanceOf(ResourceNotFoundException.class);
        assertThatThrownBy(() -> service.deletePatient(42L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void updatesExistingPatientFields() {
        Patient existing = new Patient();
        existing.setName("Old Name");
        PatientDto request = new PatientDto();
        request.setName("New Name");
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);
        when(mapper.toDto(existing)).thenReturn(request);

        assertThat(service.updatePatient(1L, request)).isSameAs(request);
        assertThat(existing.getName()).isEqualTo("New Name");
        verify(repository).save(existing);
    }

    @Test
    void deletesExistingPatient() {
        Patient existing = new Patient();
        when(repository.findById(1L)).thenReturn(Optional.of(existing));

        service.deletePatient(1L);

        verify(repository).delete(existing);
        verify(repository, never()).save(any(Patient.class));
    }
}
