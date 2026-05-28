package com.smart_caresync_system.patient_service.controller;

import com.smart_caresync_system.patient_service.dto.PatientRequest;
import com.smart_caresync_system.patient_service.dto.PatientResponse;
import com.smart_caresync_system.patient_service.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class PatientControllerImpl implements PatientController {

    private final PatientService patientService;

    @Override
    public ResponseEntity<PatientResponse> createPatient(PatientRequest patientRequest) {
        PatientResponse patientResponse = patientService.createPatient(patientRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(patientResponse);
    }

    @Override
    public ResponseEntity<PatientResponse> getPatientById(Long patientId) {
        PatientResponse patientResponse = patientService.getPatientById(patientId);
        return ResponseEntity.status(HttpStatus.OK).body(patientResponse);
    }

    @Override
    public ResponseEntity<PatientResponse> getPatientBySsn(String patientSsn) {
        PatientResponse patientResponse = patientService.getPatientBySsn(patientSsn);
        return ResponseEntity.status(HttpStatus.OK).body(patientResponse);
    }

    @Override
    public ResponseEntity<Void> deletePatientById(Long patientId) {
        patientService.deletePatientById(patientId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @Override
    public ResponseEntity<List<PatientResponse>> getAllPatients(int page, int size) {
        List<PatientResponse> patientResponse = patientService.getAllPatients(page, size);
        return ResponseEntity.status(HttpStatus.OK).body(patientResponse);
    }

    @Override
    public ResponseEntity<PatientResponse> updatePatientById(PatientRequest patientRequest, Long patientId) {

        return null;
    }
}
