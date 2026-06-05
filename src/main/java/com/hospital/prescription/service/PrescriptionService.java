package com.hospital.prescription.service;

import com.hospital.prescription.model.Prescription;
import java.util.List;

/**
 * Service interface defining business logic operations for Prescription management.
 */
public interface PrescriptionService {

    /**
     * Create and assign a prescription to a patient.
     * @param patientId ID of the patient
     * @param prescription prescription details
     * @return the saved prescription
     */
    Prescription createPrescription(Long patientId, Prescription prescription);

    /**
     * Get all prescriptions in the system.
     * @return list of prescriptions
     */
    List<Prescription> getAllPrescriptions();

    /**
     * Get all prescriptions for a specific patient.
     * @param patientId ID of the patient
     * @return list of prescriptions
     */
    List<Prescription> getPrescriptionsByPatientId(Long patientId);

    /**
     * Get a prescription by its unique ID.
     * @param id prescription ID
     * @return the prescription
     */
    Prescription getPrescriptionById(Long id);

    /**
     * Update details of an existing prescription.
     * @param id prescription ID to update
     * @param prescriptionDetails new details
     * @return the updated prescription
     */
    Prescription updatePrescription(Long id, Prescription prescriptionDetails);

    /**
     * Delete a prescription from the system by ID.
     * @param id prescription ID to delete
     */
    void deletePrescription(Long id);
}
