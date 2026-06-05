package com.hospital.prescription.repository;

import com.hospital.prescription.model.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Prescription entity.
 * Extends JpaRepository to get basic CRUD operations.
 */
@Repository
public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {
    
    /**
     * Custom finder method. Spring Data JPA automatically parses this method name
     * and generates an SQL query: SELECT * FROM prescriptions WHERE patient_id = ?
     * 
     * @param patientId ID of the patient
     * @return List of prescriptions belonging to the patient
     */
    List<Prescription> findByPatientId(Long patientId);
}
