package com.patientservice.service;


import com.patientservice.model.Patient;
import com.patientservice.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository repository;

    public PatientServiceImpl(PatientRepository repository) {
        this.repository = repository;
    }

    @Override
    public Patient savePatient(Patient patient) {
        return repository.save(patient);
    }

    @Override
    public Patient getPatientById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
    }

    @Override
    public Patient getPatientByPolicy(String policyNumber) {
        return repository.findByPolicyNumber(policyNumber)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
    }

    @Override
    public List<Patient> getAllPatients() {
        return repository.findAll();
    }

    @Override
    public Patient updatePatient(Long id, Patient updated) {
        Patient p = getPatientById(id);

        p.setFirstName(updated.getFirstName());
        p.setLastName(updated.getLastName());
        p.setGender(updated.getGender());
        p.setDateOfBirth(updated.getDateOfBirth());
        p.setPolicyNumber(updated.getPolicyNumber());
        p.setPhone(updated.getPhone());
        p.setAddress(updated.getAddress());

        return repository.save(p);
    }

    @Override
    public void deletePatient(Long id) {
        repository.deleteById(id);
    }
}
