package com.policyservice.controller;

import com.policyservice.dto.PolicyRequest;
import com.policyservice.dto.PolicyResponse;
import com.policyservice.service.PolicyService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/policies")
public class PolicyController {

    private final PolicyService service;

    public PolicyController(PolicyService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<PolicyResponse> create(@Valid @RequestBody PolicyRequest request) {
        return ResponseEntity.ok(service.createPolicy(request));
    }

    @GetMapping("/{policyNumber}")
    public ResponseEntity<PolicyResponse> get(@PathVariable String policyNumber) {
        return ResponseEntity.ok(service.getByPolicyNumber(policyNumber));
    }

    @GetMapping
    public ResponseEntity<List<PolicyResponse>> list() {
        return ResponseEntity.ok(service.listAll());
    }

    @PutMapping("/{policyNumber}")
    public ResponseEntity<PolicyResponse> update(@PathVariable String policyNumber, @Valid @RequestBody PolicyRequest request) {
        return ResponseEntity.ok(service.updatePolicy(policyNumber, request));
    }

    @DeleteMapping("/{policyNumber}")
    public ResponseEntity<Void> delete(@PathVariable String policyNumber) {
        service.deleteByPolicyNumber(policyNumber);
        return ResponseEntity.noContent().build();
    }
}

