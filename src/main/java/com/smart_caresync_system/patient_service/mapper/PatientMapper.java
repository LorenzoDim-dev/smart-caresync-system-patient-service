package com.smart_caresync_system.patient_service.mapper;

import com.smart_caresync_system.patient_service.dto.PatientRequest;
import com.smart_caresync_system.patient_service.dto.PatientResponse;
import com.smart_caresync_system.patient_service.model.Patient;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PatientMapper {

    PatientResponse toResponse(Patient patient);

    Patient toEntity(PatientRequest request);

    List<PatientResponse> toResponseList(List<Patient> patients);
}
