package com.loan.loan_system.dto;

import com.loan.loan_system.entity.LoanType;
import lombok.Data;

@Data
public class LoanProductRequestDTO {

    private String name;
    private LoanType type;

    private Double interestRate;
    private Integer minTenure;
    private Integer maxTenure;

    private Double minIncome;
    private Integer minCreditScore;

    private Double maxFoir;
}