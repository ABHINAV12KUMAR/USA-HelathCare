package com.eligibilityservice.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "insurance_policy")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InsurancePolicy {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String policyNumber;

    private boolean active;

    private String coverage;            // CSV: OPD,INPATIENT,SURGERY,LAB,PHARMACY
    private Double deductibleRemaining;
    private Double copay;
    private Double allowedAmount;
    private String notes;
}
