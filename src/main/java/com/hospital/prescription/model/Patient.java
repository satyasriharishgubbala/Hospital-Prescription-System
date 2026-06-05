package com.hospital.prescription.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Entity representing a Patient in the database.
 * 
 * Lombok annotations:
 * @Data: Generates Getters, Setters, toString, equals, and hashCode.
 * @NoArgsConstructor: Generates a zero-argument constructor.
 * @AllArgsConstructor: Generates a constructor with all arguments.
 * @Builder: Enables the Builder pattern for object creation.
 * 
 * JPA annotations:
 * @Entity: Declares this class as a JPA Entity mapped to a database table.
 * @Table: Explicitly configures table details (e.g. table name).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "patients")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name = "gender")
    private String gender;

    /**
     * Bidirectional One-to-Many Relationship with Prescription.
     * - mappedBy = "patient": Refers to the field 'patient' in the Prescription entity.
     * - cascade = CascadeType.ALL: Operations on Patient (persist, remove) cascade to their prescriptions.
     * - orphanRemoval = true: If a prescription is removed from this list, it's deleted from the DB.
     * - @JsonManagedReference: Prevents infinite recursion when serializing to JSON.
     */
    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    @Builder.Default
    private List<Prescription> prescriptions = new ArrayList<>();
}
