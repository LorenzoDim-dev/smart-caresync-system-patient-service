package com.smart_caresync_system.patient_service.constant;

public class RestApiPath {
    public static final String API_V1 = "/api/v1";
    public static final String PATIENTS = API_V1 +  "/patients";
    public static final String PATIENT_BY_ID = "/{patientId}";
    public static final String PATIENT_BY_SSN = "ssn/{patientSsn}";
}
