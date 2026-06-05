package com.hospital.prescription.service;

import com.hospital.prescription.exception.ResourceNotFoundException;
import com.hospital.prescription.model.Patient;
import com.hospital.prescription.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service implementation containing core business logic for Patients.
 * 
 * Lombok's @RequiredArgsConstructor creates a constructor for all final fields,
 * enabling Spring to perform constructor-based dependency injection.
 */
@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    @Override
    public Patient createPatient(Patient patient) {
        // Saves and returns the newly created patient
        return patientRepository.save(patient);
    }

    @Override
    public List<Patient> getAllPatients() {
        // Retrieves all patient records
        return patientRepository.findAll();
    }

    @Override
    public Patient getPatientById(Long id) {
        // Tries to find patient, or throws custom ResourceNotFoundException
        return patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with ID: " + id));
    }

    @Override
    public Patient updatePatient(Long id, Patient patientDetails) {
        // Find existing patient
        Patient patient = getPatientById(id);
        
        // Update fields with new values
        patient.setFirstName(patientDetails.getFirstName());
        patient.setLastName(patientDetails.getLastName());
        patient.setEmail(patientDetails.getEmail());
        patient.setPhoneNumber(patientDetails.getPhoneNumber());
        patient.setDateOfBirth(patientDetails.getDateOfBirth());
        patient.setGender(patientDetails.getGender());
        
        // Save the updated entity
        return patientRepository.save(patient);
    }

    @Override
    public void deletePatient(Long id) {
        // Check if patient exists, then delete
        Patient patient = getPatientById(id);
        patientRepository.delete(patient);
    }
}
