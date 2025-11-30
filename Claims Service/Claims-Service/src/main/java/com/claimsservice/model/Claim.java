package com.claimsservice.model;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "claims")
public class Claim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String claimNumber;
    private Long patientId;
    private String policyNumber;

    private LocalDate dateOfService;
    private Double claimAmount;

    private String status;   // SUBMITTED / APPROVED / REJECTED
    private String remarks;
}
