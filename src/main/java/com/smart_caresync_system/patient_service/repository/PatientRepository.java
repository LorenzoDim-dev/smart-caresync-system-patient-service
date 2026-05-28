package com.smart_caresync_system.patient_service.repository;

import com.smart_caresync_system.patient_service.model.Patient;
import com.smart_caresync_system.patient_service.model.enums.PatientStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    Optional<Patient> findBySsn(String ssn);

    Page<Patient> findByStatus(PatientStatus status, Pageable pageable);
}
