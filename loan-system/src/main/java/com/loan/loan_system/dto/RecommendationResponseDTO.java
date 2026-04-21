package com.loan.loan_system.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class RecommendationResponseDTO {

    private String loanName;
    private Boolean eligible;

    private BigDecimal emi;
    private BigDecimal interestRate;

    private BigDecimal score;
}