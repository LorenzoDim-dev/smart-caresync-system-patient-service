package com.smart_caresync_system.patient_service.service.impl;

import com.smart_caresync_system.patient_service.dto.PatientRequest;
import com.smart_caresync_system.patient_service.dto.PatientResponse;
import com.smart_caresync_system.patient_service.exception.PatientAlreadyExistsException;
import com.smart_caresync_system.patient_service.exception.PatientInactiveException;
import com.smart_caresync_system.patient_service.exception.PatientNotFoundException;
import com.smart_caresync_system.patient_service.mapper.PatientMapper;
import com.smart_caresync_system.patient_service.model.Patient;
import com.smart_caresync_system.patient_service.model.enums.PatientStatus;
import com.smart_caresync_system.patient_service.repository.PatientRepository;
import com.smart_caresync_system.patient_service.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    private final PatientMapper patientMapper;


    @Override
    public PatientResponse createPatient(PatientRequest request) {
        Optional<Patient> patientBySsn = patientRepository.findBySsn(request.getSsn());
        if (patientBySsn.isEmpty()) {
            Patient patient = patientMapper.toEntity(request);
            patient.setStatus(PatientStatus.ACTIVE);
            return patientMapper.toResponse(patientRepository.save(patient));
        } else throw new PatientAlreadyExistsException("Doctor already exists");
    }

    @Override
    public PatientResponse getPatientById(Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new PatientNotFoundException("Patient with id " + patientId + " not found"));

        if (patient.isActive()) {
            return patientMapper.toResponse(patient);
        } else throw new PatientInactiveException("Patient with id " + patientId + " is already inactive");


    }

    @Override
    public PatientResponse updatePatient(PatientRequest request, Long patientId) {
        return null;
    }

    @Override
    public void deletePatientById(Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new PatientNotFoundException("Patient with id " + patientId + " not found"));

        if (patient.isActive()) {
            patient.setStatus(PatientStatus.INACTIVE);
            Patient newPatient =  patientRepository.save(patient);
        } else throw new PatientInactiveException("Patient with id " + patientId + " is already inactive");


    }

    @Override
    public List<PatientResponse> getAllPatients(int page, int size) {

        Pageable pageRequest = PageRequest.of(page, size);

        return patientMapper.toResponseList(
                patientRepository.findByStatus(PatientStatus.ACTIVE, pageRequest)
                        .getContent()
        );

    }

    @Override
    public PatientResponse getPatientBySsn(String ssn) {
        Patient patient = patientRepository.findBySsn(ssn)
                .orElseThrow(() -> new PatientAlreadyExistsException("Patient with ssn " + ssn + " not found"));

        if (patient.isActive()) {
            return patientMapper.toResponse(patient);
        }else throw new PatientInactiveException("This patient  is already inactive");
    }

//    @Override
//    public Boolean isActive(Long patientId) {
//        Patient patient = patientRepository.findById(patientId)
//                .orElseThrow(() -> new PatientInactiveException("Patient with id " + patientId + "is already inactive"));
//
//    }
}
