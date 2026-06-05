package com.hospital.prescription.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

/**
 * Entity representing a Prescription in the database.
 * 
 * Lombok annotations:
 * @Data: Generates getters, setters, toString, equals, and hashCode.
 * @NoArgsConstructor: Generates zero-argument constructor.
 * @AllArgsConstructor: Generates constructor with all arguments.
 * @Builder: Enables builder pattern.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "prescriptions")
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "medication_name", nullable = false)
    private String medicationName;

    @Column(name = "dosage", nullable = false)
    private String dosage;

    @Column(name = "instructions")
    private String instructions;

    @Column(name = "issue_date", nullable = false)
    private LocalDate issueDate;

    @Column(name = "expiry_date")
    private LocalDate expiryDate;

    /**
     * Many-to-One Relationship with Patient.
     * - Many prescriptions can be assigned to one patient.
     * - @JoinColumn: Specifies 'patient_id' as the foreign key column.
     * - @JsonBackReference: Prevents infinite recursion during JSON serialization.
     * - @ToString.Exclude & @EqualsAndHashCode.Exclude: Prevent infinite circular loops in Lombok-generated methods.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    @JsonBackReference
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Patient patient;
}
