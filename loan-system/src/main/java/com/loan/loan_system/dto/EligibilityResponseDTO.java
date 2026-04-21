package com.loan.loan_system.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
public class EligibilityResponseDTO {

    private Boolean eligible;

    private BigDecimal approvedAmount;
    private BigDecimal maxEligibleLoan;

    private BigDecimal emi;
    private BigDecimal interestRate;

    private BigDecimal foir;
    private BigDecimal riskScore;

    private List<String> reasons;
    private String message;
}