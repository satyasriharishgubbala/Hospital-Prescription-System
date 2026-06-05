package com.hospital.prescription.repository;

import com.hospital.prescription.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Patient entity.
 * Extends JpaRepository to get CRUD operations (create, read, update, delete).
 * Spring Data JPA automatically generates the implementation at runtime.
 */
@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
    // Custom database search query methods can be defined here if needed,
    // e.g., Patient findByEmail(String email);
}
