package com.eligibilityservice.service;



import com.eligibilityservice.dto.EligibilityResponse;
import com.eligibilityservice.model.EligibilityCheck;
import com.eligibilityservice.model.InsurancePolicy;
import com.eligibilityservice.repository.EligibilityCheckRepository;
import com.eligibilityservice.repository.InsurancePolicyRepository;
import com.eligibilityservice.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class EligibilityService {

    private final InsurancePolicyRepository policyRepo;
    private final PatientRepository patientRepo;
    private final EligibilityCheckRepository checkRepo;

    public EligibilityService(InsurancePolicyRepository policyRepo,
                              PatientRepository patientRepo,
                              EligibilityCheckRepository checkRepo) {
        this.policyRepo = policyRepo;
        this.patientRepo = patientRepo;
        this.checkRepo = checkRepo;
    }

    public EligibilityResponse checkEligibility(String policyNumber, String dateOfService, Long patientId) {
        Optional<InsurancePolicy> pOpt = policyRepo.findByPolicyNumber(policyNumber);
        if (pOpt.isEmpty()) {
            throw new IllegalArgumentException("Policy not found");
        }
        InsurancePolicy p = pOpt.get();

        EligibilityResponse resp = EligibilityResponse.builder()
                .policyActive(p.isActive())
                .coverage(p.getCoverage())
                .allowedAmount(p.getAllowedAmount())
                .copay(p.getCopay())
                .deductibleRemaining(p.getDeductibleRemaining())
                .notes(p.getNotes())
                .build();

        // persist check
        EligibilityCheck check = EligibilityCheck.builder()
                .policyNumber(policyNumber)
                .patientId(patientId)
                .dateOfService(dateOfService)
                .eligible(p.isActive()) // business logic can be extended
                .coverage(p.getCoverage())
                .allowedAmount(p.getAllowedAmount())
                .copay(p.getCopay())
                .deductibleRemaining(p.getDeductibleRemaining())
                .notes(p.getNotes())
                .checkedAt(LocalDateTime.now())
                .build();
        checkRepo.save(check);

        return resp;
    }
}
