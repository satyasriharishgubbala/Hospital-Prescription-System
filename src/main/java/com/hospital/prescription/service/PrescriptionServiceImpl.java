package com.hospital.prescription.service;

import com.hospital.prescription.exception.ResourceNotFoundException;
import com.hospital.prescription.model.Patient;
import com.hospital.prescription.model.Prescription;
import com.hospital.prescription.repository.PatientRepository;
import com.hospital.prescription.repository.PrescriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service implementation containing core business logic for Prescriptions.
 */
@Service
@RequiredArgsConstructor
public class PrescriptionServiceImpl implements PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    private final PatientRepository patientRepository;

    @Override
    public Prescription createPrescription(Long patientId, Prescription prescription) {
        // Find patient first, throw exception if they do not exist
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Cannot create prescription. Patient not found with ID: " + patientId));
        
        // Link the prescription to the patient
        prescription.setPatient(patient);
        
        // Save prescription
        return prescriptionRepository.save(prescription);
    }

    @Override
    public List<Prescription> getAllPrescriptions() {
        return prescriptionRepository.findAll();
    }

    @Override
    public List<Prescription> getPrescriptionsByPatientId(Long patientId) {
        // Verify patient exists first
        if (!patientRepository.existsById(patientId)) {
            throw new ResourceNotFoundException("Patient not found with ID: " + patientId);
        }
        return prescriptionRepository.findByPatientId(patientId);
    }

    @Override
    public Prescription getPrescriptionById(Long id) {
        return prescriptionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Prescription not found with ID: " + id));
    }

    @Override
    public Prescription updatePrescription(Long id, Prescription prescriptionDetails) {
        // Retrieve the existing prescription
        Prescription prescription = getPrescriptionById(id);
        
        // Update its details (note that we typically do not change the associated patient)
        prescription.setMedicationName(prescriptionDetails.getMedicationName());
        prescription.setDosage(prescriptionDetails.getDosage());
        prescription.setInstructions(prescriptionDetails.getInstructions());
        prescription.setIssueDate(prescriptionDetails.getIssueDate());
        prescription.setExpiryDate(prescriptionDetails.getExpiryDate());
        
        return prescriptionRepository.save(prescription);
    }

    @Override
    public void deletePrescription(Long id) {
        // Verify the prescription exists before deleting
        Prescription prescription = getPrescriptionById(id);
        prescriptionRepository.delete(prescription);
    }
}
