package com.eligibilityservice.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EligibilityResponse {
    private boolean policyActive;
    private String coverage;
    private Double allowedAmount;
    private Double copay;
    private Double deductibleRemaining;
    private String notes;
}
