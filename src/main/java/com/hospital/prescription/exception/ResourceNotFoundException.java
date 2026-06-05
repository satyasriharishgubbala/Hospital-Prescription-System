package com.hospital.prescription.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Custom exception to be thrown when a requested resource (like Patient or Prescription)
 * is not found in the database.
 * 
 * The @ResponseStatus annotation ensures that Spring MVC will automatically map
 * this exception to an HTTP 404 Not Found status code.
 */
@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
