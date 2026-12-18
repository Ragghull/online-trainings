package com.exception;

// custom exception for enroll errors (unchecked)
public class EnrollmentException extends RuntimeException {
    public EnrollmentException(String message) {
        super(message);
    }
}
