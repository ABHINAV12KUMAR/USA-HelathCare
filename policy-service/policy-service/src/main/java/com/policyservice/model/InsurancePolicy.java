package com.policyservice.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "insurance_policy", indexes = {@Index(name = "idx_policy_number", columnList = "policyNumber")})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InsurancePolicy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String policyNumber;

    private boolean active;

    /**
     * coverage types CSV: OPD,INPATIENT,SURGERY,LAB,PHARMACY
     */
    private String coverage;

    private Double deductibleRemaining;

    private Double copay;

    private Double allowedAmount;

    @Column(length = 2000)
    private String notes;
}
