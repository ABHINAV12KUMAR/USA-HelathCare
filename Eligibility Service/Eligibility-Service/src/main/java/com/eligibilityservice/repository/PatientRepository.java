package com.eligibilityservice.repository;


import com.eligibilityservice.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    Optional<Patient> findByInsuranceId(String insuranceId);
}
