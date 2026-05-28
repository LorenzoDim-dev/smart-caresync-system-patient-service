package com.smart_caresync_system.patient_service.model;

import com.smart_caresync_system.patient_service.model.enums.PatientStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "patients")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Patient {

    public boolean isActive(){
        return this.status == PatientStatus.ACTIVE;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long patientId;

    private String name;

    private String surname;

    private String email;

    private String phoneNumber;

    private String address;

    private String city;

    private LocalDate dateOfBirth;

    @Column(unique = true)
    private String ssn;

    @Enumerated(EnumType.STRING)
    private PatientStatus status;
}
