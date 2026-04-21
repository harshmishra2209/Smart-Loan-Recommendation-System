package com.loan.loan_system.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "eligibility_results")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EligibilityResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "application_id")
    private LoanApplication application;

    private Boolean isEligible;

    private BigDecimal approvedAmount;
    private BigDecimal emi;
    private BigDecimal interestRate;

    private BigDecimal foir;
    private BigDecimal riskScore;

    // 🔥 NEW
    private BigDecimal maxEligibleLoan;

    @Column(length = 1000)
    private String reasons;

    private String message;

    private LocalDateTime createdAt;
}