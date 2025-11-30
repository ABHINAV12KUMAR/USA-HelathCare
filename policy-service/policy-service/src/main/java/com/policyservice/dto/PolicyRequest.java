package com.policyservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PolicyRequest {

    @NotBlank
    private String policyNumber;

    @NotNull
    private Boolean active;

    private String coverage;

    private Double deductibleRemaining;

    private Double copay;

    private Double allowedAmount;

    private String notes;
}
