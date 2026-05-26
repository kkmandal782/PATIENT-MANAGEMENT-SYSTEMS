package com.pm.patient_service.exception;

public class EmailAlreadyExixtsException extends RuntimeException {
    public EmailAlreadyExixtsException(String message) {
        super(message);
    }
}
