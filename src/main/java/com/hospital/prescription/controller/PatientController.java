package com.hospital.prescription.controller;

import com.hospital.prescription.model.Patient;
import com.hospital.prescription.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Patient Management APIs.
 * Exposes endpoints to create, read, update, and delete patients.
 * 
 * @RestController: Combines @Controller and @ResponseBody (returns objects as JSON).
 * @RequestMapping("/api/patients"): Base URL for all endpoints in this controller.
 */
@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    /**
     * Create a new Patient.
     * POST http://localhost:8080/api/patients
     * 
     * @param patient Patient details from the request body
     * @return The created patient with status code 201 Created
     */
    @PostMapping
    public ResponseEntity<Patient> createPatient(@RequestBody Patient patient) {
        Patient savedPatient = patientService.createPatient(patient);
        return new ResponseEntity<>(savedPatient, HttpStatus.CREATED);
    }

    /**
     * Get all Patients.
     * GET http://localhost:8080/api/patients
     * 
     * @return List of all patients in the system
     */
    @GetMapping
    public ResponseEntity<List<Patient>> getAllPatients() {
        List<Patient> patients = patientService.getAllPatients();
        return ResponseEntity.ok(patients);
    }

    /**
     * Get Patient by ID.
     * GET http://localhost:8080/api/patients/{id}
     * 
     * @param id The ID of the patient to find
     * @return The patient details
     */
    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatientById(@PathVariable Long id) {
        Patient patient = patientService.getPatientById(id);
        return ResponseEntity.ok(patient);
    }

    /**
     * Update Patient details.
     * PUT http://localhost:8080/api/patients/{id}
     * 
     * @param id The ID of the patient to update
     * @param patientDetails The new patient details
     * @return The updated patient entity
     */
    @PutMapping("/{id}")
    public ResponseEntity<Patient> updatePatient(
            @PathVariable Long id, 
            @RequestBody Patient patientDetails) {
        
        Patient updatedPatient = patientService.updatePatient(id, patientDetails);
        return ResponseEntity.ok(updatedPatient);
    }

    /**
     * Delete Patient by ID.
     * DELETE http://localhost:8080/api/patients/{id}
     * 
     * @param id The ID of the patient to delete
     * @return A response entity with status 204 No Content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }
}
