package com.patientservice.controller;

import com.patientservice.model.Patient;
import com.patientservice.service.PatientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService service;

    public PatientController(PatientService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Patient> create(@RequestBody Patient patient) {
        return ResponseEntity.ok(service.savePatient(patient));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Patient> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getPatientById(id));
    }

    @GetMapping("/policy/{policyNumber}")
    public ResponseEntity<Patient> getByPolicy(@PathVariable String policyNumber) {
        return ResponseEntity.ok(service.getPatientByPolicy(policyNumber));
    }

    @GetMapping
    public ResponseEntity<List<Patient>> getAll() {
        return ResponseEntity.ok(service.getAllPatients());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Patient> update(@PathVariable Long id, @RequestBody Patient patient) {
        return ResponseEntity.ok(service.updatePatient(id, patient));
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deletePatient(id);
        return "Patient deleted successfully";
    }
}
