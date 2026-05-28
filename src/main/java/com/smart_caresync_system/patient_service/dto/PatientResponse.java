package com.smart_caresync_system.patient_service.dto;

import com.smart_caresync_system.patient_service.model.enums.PatientStatus;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientResponse {

    private Long patientId;

    private String name;

    private String surname;

    private String email;

    private PatientStatus status;

}
