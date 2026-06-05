package com.hospital.prescription.service;

import com.hospital.prescription.model.Patient;
import java.util.List;

/**
 * Service interface defining business logic operations for Patient management.
 */
public interface PatientService {
    
    /**
     * Save a new patient to the database.
     * @param patient patient entity to save
     * @return the saved patient entity
     */
    Patient createPatient(Patient patient);

    /**
     * Retrieve all patients from the database.
     * @return list of patients
     */
    List<Patient> getAllPatients();

    /**
     * Retrieve a patient by their unique ID.
     * @param id patient ID
     * @return the patient entity
     * @throws com.hospital.prescription.exception.ResourceNotFoundException if not found
     */
    Patient getPatientById(Long id);

    /**
     * Update an existing patient details.
     * @param id patient ID to update
     * @param patientDetails new details
     * @return the updated patient entity
     * @throws com.hospital.prescription.exception.ResourceNotFoundException if not found
     */
    Patient updatePatient(Long id, Patient patientDetails);

    /**
     * Delete a patient from the database by ID.
     * @param id patient ID to delete
     * @throws com.hospital.prescription.exception.ResourceNotFoundException if not found
     */
    void deletePatient(Long id);
}
