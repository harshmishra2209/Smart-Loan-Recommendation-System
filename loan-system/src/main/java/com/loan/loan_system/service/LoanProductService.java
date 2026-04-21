package com.loan.loan_system.service;

import com.loan.loan_system.dto.LoanProductRequestDTO;
import com.loan.loan_system.entity.LoanProduct;
import com.loan.loan_system.repository.LoanProductRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class LoanProductService {

    private final LoanProductRepository loanProductRepository;

    public LoanProduct createLoanProduct(LoanProductRequestDTO request) {

        // 🔴 SAFETY CHECKS (VERY IMPORTANT)

        if (request.getName() == null || request.getName().isBlank()) {
            throw new RuntimeException("Loan name is required");
        }

        if (request.getInterestRate() == null) {
            throw new RuntimeException("Interest rate is required");
        }

        if (request.getMinTenure() == null || request.getMaxTenure() == null) {
            throw new RuntimeException("Tenure range is required");
        }

        if (request.getMinIncome() == null) {
            throw new RuntimeException("Minimum income is required");
        }

        if (request.getMinCreditScore() == null) {
            throw new RuntimeException("Minimum credit score is required");
        }

        if (request.getMaxFoir() == null) {
            throw new RuntimeException("Max FOIR is required");
        }

        // 🔴 LOGICAL VALIDATIONS

        if (request.getMinTenure() > request.getMaxTenure()) {
            throw new RuntimeException("Min tenure cannot be greater than max tenure");
        }

        if (request.getInterestRate() <= 0) {
            throw new RuntimeException("Interest rate must be positive");
        }

        if (request.getMaxFoir() <= 0 || request.getMaxFoir() > 1) {
            throw new RuntimeException("FOIR must be between 0 and 1");
        }

        // ✅ CREATE ENTITY

        LoanProduct loan = new LoanProduct();

        loan.setName(request.getName());
        loan.setType(request.getType());
        loan.setInterestRate(BigDecimal.valueOf(request.getInterestRate()));
        loan.setMinTenure(request.getMinTenure());
        loan.setMaxTenure(request.getMaxTenure());
        loan.setMinIncome(BigDecimal.valueOf(request.getMinIncome()));
        loan.setMinCreditScore(request.getMinCreditScore());
        loan.setMaxFoir(BigDecimal.valueOf(request.getMaxFoir()));
        loan.setCreatedAt(LocalDateTime.now());

        return loanProductRepository.save(loan);
    }
}