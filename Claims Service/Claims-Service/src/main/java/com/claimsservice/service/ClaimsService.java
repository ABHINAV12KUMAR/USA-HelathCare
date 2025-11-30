package com.claimsservice.service;


import com.claimsservice.model.Claim;

public interface ClaimsService {

    Claim submitClaim(Claim claim);

    Claim getClaimByNumber(String claimNumber);

    Claim updateClaimStatus(String claimNumber, String status, String remarks);
}
