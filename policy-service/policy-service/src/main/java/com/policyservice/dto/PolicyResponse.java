package com.policyservice.dto;

import lombok.Builder;
import lombok.Data;

@Data @Builder
public class PolicyResponse {
    private Long id;
    private String policyNumber;
    private Boolean active;
    private String coverage;
    private Double deductibleRemaining;
    private Double copay;
    private Double allowedAmount;
    private String notes;
}
