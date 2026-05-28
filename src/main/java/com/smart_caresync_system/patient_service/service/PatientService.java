package com.smart_caresync_system.patient_service.service;

import com.smart_caresync_system.patient_service.dto.PatientRequest;
import com.smart_caresync_system.patient_service.dto.PatientResponse;

import java.util.List;

public interface PatientService {

     PatientResponse createPatient(PatientRequest request);

     PatientResponse getPatientById(Long patientId);

     PatientResponse updatePatient(PatientRequest request,Long patientId);

     void deletePatientById(Long patientId);

     List<PatientResponse> getAllPatients(int page, int size);

     PatientResponse getPatientBySsn(String ssn);

//     Boolean isActive(Long patientId);

}
