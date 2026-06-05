package com.hospital.prescription;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Entry Point for the Hospital Prescription Management System.
 * 
 * The @SpringBootApplication annotation enables:
 * 1. Component Scanning: Automatically detects controllers, services, repositories, etc.
 * 2. Auto-Configuration: Automatically configures Spring beans based on libraries in the classpath.
 * 3. Configuration: Allows registering extra beans or importing configurations.
 */
@SpringBootApplication
public class HospitalPrescriptionApplication {

    public static void main(String[] args) {
        // Launches the embedded Tomcat server and starts the Spring Application context
        SpringApplication.run(HospitalPrescriptionApplication.class, args);
    }
}
