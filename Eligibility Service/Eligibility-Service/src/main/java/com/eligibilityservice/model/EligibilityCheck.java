package com.eligibilityservice.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "eligibility_check")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class EligibilityCheck {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String policyNumber;
    private Long patientId;
    private String dateOfService; // or LocalDate
    private boolean eligible;
    private String coverage;
    private Double allowedAmount;
    private Double copay;
    private Double deductibleRemaining;
    private String notes;

    private LocalDateTime checkedAt;
}
