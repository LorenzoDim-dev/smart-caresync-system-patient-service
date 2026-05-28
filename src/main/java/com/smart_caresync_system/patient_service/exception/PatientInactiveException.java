package com.smart_caresync_system.patient_service.exception;

public class PatientInactiveException extends RuntimeException {
    public PatientInactiveException(String message) {
        super(message);
    }
}
