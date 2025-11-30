package com.policyservice.service;


import com.policyservice.dto.PolicyRequest;
import com.policyservice.dto.PolicyResponse;
import com.policyservice.exception.ResourceNotFoundException;
import com.policyservice.model.InsurancePolicy;
import com.policyservice.repository.InsurancePolicyRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PolicyServiceImpl implements PolicyService {

    private final InsurancePolicyRepository repo;

    public PolicyServiceImpl(InsurancePolicyRepository repo) {
        this.repo = repo;
    }

    @Override
    public PolicyResponse createPolicy(PolicyRequest request) {
        InsurancePolicy p = InsurancePolicy.builder()
                .policyNumber(request.getPolicyNumber())
                .active(request.getActive())
                .coverage(request.getCoverage())
                .deductibleRemaining(request.getDeductibleRemaining())
                .copay(request.getCopay())
                .allowedAmount(request.getAllowedAmount())
                .notes(request.getNotes())
                .build();
        InsurancePolicy saved = repo.save(p);
        return mapToResponse(saved);
    }

    @Override
    public PolicyResponse getByPolicyNumber(String policyNumber) {
        InsurancePolicy p = repo.findByPolicyNumber(policyNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Policy not found: " + policyNumber));
        return mapToResponse(p);
    }

    @Override
    public PolicyResponse updatePolicy(String policyNumber, PolicyRequest request) {
        InsurancePolicy p = repo.findByPolicyNumber(policyNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Policy not found: " + policyNumber));
        p.setActive(request.getActive());
        p.setCoverage(request.getCoverage());
        p.setDeductibleRemaining(request.getDeductibleRemaining());
        p.setCopay(request.getCopay());
        p.setAllowedAmount(request.getAllowedAmount());
        p.setNotes(request.getNotes());
        InsurancePolicy updated = repo.save(p);
        return mapToResponse(updated);
    }

    @Override
    public List<PolicyResponse> listAll() {
        return repo.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public void deleteByPolicyNumber(String policyNumber) {
        InsurancePolicy p = repo.findByPolicyNumber(policyNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Policy not found: " + policyNumber));
        repo.delete(p);
    }

    private PolicyResponse mapToResponse(InsurancePolicy p) {
        return PolicyResponse.builder()
                .id(p.getId())
                .policyNumber(p.getPolicyNumber())
                .active(p.isActive())
                .coverage(p.getCoverage())
                .deductibleRemaining(p.getDeductibleRemaining())
                .copay(p.getCopay())
                .allowedAmount(p.getAllowedAmount())
                .notes(p.getNotes())
                .build();
    }
}
