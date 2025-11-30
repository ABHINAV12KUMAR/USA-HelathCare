package com.claimsservice.service;

import com.claimsservice.model.Claim;
import com.claimsservice.repository.ClaimsRepository;
import org.springframework.stereotype.Service;

@Service
public class ClaimsServiceImpl implements ClaimsService {

    private final ClaimsRepository repo;

    public ClaimsServiceImpl(ClaimsRepository repo) {
        this.repo = repo;
    }

    @Override
    public Claim submitClaim(Claim claim) {
        claim.setStatus("SUBMITTED");
        return repo.save(claim);
    }

    @Override
    public Claim getClaimByNumber(String claimNumber) {
        return repo.findByClaimNumber(claimNumber)
                .orElseThrow(() -> new RuntimeException("Claim not found"));
    }

    @Override
    public Claim updateClaimStatus(String claimNumber, String status, String remarks) {
        Claim claim = getClaimByNumber(claimNumber);

        claim.setStatus(status);
        claim.setRemarks(remarks);

        return repo.save(claim);
    }
}
