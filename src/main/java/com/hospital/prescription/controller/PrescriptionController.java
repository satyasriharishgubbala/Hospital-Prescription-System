package com.hospital.prescription.controller;

import com.hospital.prescription.model.Prescription;
import com.hospital.prescription.service.PrescriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Prescription Management APIs.
 * Exposes endpoints to manage prescriptions.
 * 
 * @RestController: Signals Spring that this is a REST controller returning JSON.
 * @RequestMapping("/api"): Base URL prefix for endpoints in this controller.
 */
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    /**
     * Create a prescription for a specific patient.
     * POST http://localhost:8080/api/patients/{patientId}/prescriptions
     * 
     * @param patientId The ID of the patient to prescribe for
     * @param prescription The prescription details from request body
     * @return The created prescription with status 201 Created
     */
    @PostMapping("/patients/{patientId}/prescriptions")
    public ResponseEntity<Prescription> createPrescription(
            @PathVariable Long patientId,
            @RequestBody Prescription prescription) {
        
        Prescription savedPrescription = prescriptionService.createPrescription(patientId, prescription);
        return new ResponseEntity<>(savedPrescription, HttpStatus.CREATED);
    }

    /**
     * Get all prescriptions in the system.
     * GET http://localhost:8080/api/prescriptions
     * 
     * @return List of all prescriptions
     */
    @GetMapping("/prescriptions")
    public ResponseEntity<List<Prescription>> getAllPrescriptions() {
        List<Prescription> prescriptions = prescriptionService.getAllPrescriptions();
        return ResponseEntity.ok(prescriptions);
    }

    /**
     * Get all prescriptions for a specific patient.
     * GET http://localhost:8080/api/patients/{patientId}/prescriptions
     * 
     * @param patientId The ID of the patient
     * @return List of prescriptions belonging to the patient
     */
    @GetMapping("/patients/{patientId}/prescriptions")
    public ResponseEntity<List<Prescription>> getPrescriptionsByPatientId(@PathVariable Long patientId) {
        List<Prescription> prescriptions = prescriptionService.getPrescriptionsByPatientId(patientId);
        return ResponseEntity.ok(prescriptions);
    }

    /**
     * Get a prescription by its unique ID.
     * GET http://localhost:8080/api/prescriptions/{id}
     * 
     * @param id The ID of the prescription to find
     * @return The prescription details
     */
    @GetMapping("/prescriptions/{id}")
    public ResponseEntity<Prescription> getPrescriptionById(@PathVariable Long id) {
        Prescription prescription = prescriptionService.getPrescriptionById(id);
        return ResponseEntity.ok(prescription);
    }

    /**
     * Update an existing prescription.
     * PUT http://localhost:8080/api/prescriptions/{id}
     * 
     * @param id The ID of the prescription to update
     * @param prescriptionDetails The new prescription details
     * @return The updated prescription
     */
    @PutMapping("/prescriptions/{id}")
    public ResponseEntity<Prescription> updatePrescription(
            @PathVariable Long id,
            @RequestBody Prescription prescriptionDetails) {
        
        Prescription updatedPrescription = prescriptionService.updatePrescription(id, prescriptionDetails);
        return ResponseEntity.ok(updatedPrescription);
    }

    /**
     * Delete a prescription by ID.
     * DELETE http://localhost:8080/api/prescriptions/{id}
     * 
     * @param id The ID of the prescription to delete
     * @return Response status 204 No Content
     */
    @DeleteMapping("/prescriptions/{id}")
    public ResponseEntity<Void> deletePrescription(@PathVariable Long id) {
        prescriptionService.deletePrescription(id);
        return ResponseEntity.noContent().build();
    }
}
