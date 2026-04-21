package com.loan.loan_system.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;


import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "loan_products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanProduct {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    @Enumerated(EnumType.STRING)
    private LoanType type;

    @NotNull
    private BigDecimal interestRate;

    @NotNull
    private Integer minTenure;

    @NotNull
    private Integer maxTenure;

    @NotNull
    private BigDecimal minIncome;

    @NotNull
    private Integer minCreditScore;

    @NotNull
    private BigDecimal maxFoir;

    private LocalDateTime createdAt;
}