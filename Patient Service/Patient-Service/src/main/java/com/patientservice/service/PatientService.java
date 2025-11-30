package com.patientservice.service;


import com.patientservice.model.Patient;

import java.util.List;

public interface PatientService {

    Patient savePatient(Patient patient);

    Patient getPatientById(Long id);

    Patient getPatientByPolicy(String policyNumber);

    List<Patient> getAllPatients();

    Patient updatePatient(Long id, Patient updated);

    void deletePatient(Long id);
}

