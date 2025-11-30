package com.eligibilityservice.controller;


import com.eligibilityservice.dto.EligibilityResponse;
import com.eligibilityservice.service.EligibilityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/eligibility")
public class EligibilityController {

    private final EligibilityService service;

    public EligibilityController(EligibilityService service) {
        this.service = service;
    }

    /**
     * Example:
     * GET /api/eligibility/check?policyNumber=POL123&dateOfService=2025-11-28&patientId=1
     */
    @GetMapping("/check")
    public ResponseEntity<EligibilityResponse> check(
            @RequestParam String policyNumber,
            @RequestParam String dateOfService,
            @RequestParam(required = false) Long patientId
    ) {
        EligibilityResponse resp = service.checkEligibility(policyNumber, dateOfService, patientId);
        return ResponseEntity.ok(resp);
    }
}
