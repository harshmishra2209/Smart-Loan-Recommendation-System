package com.loan.loan_system.engine;

import com.loan.loan_system.entity.*;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class EligibilityEngine {

    public static EligibilityResult evaluate(User user,
                                             LoanProduct product,
                                             LoanApplication app) {

        boolean isEligible = true;

        // 🔹 BASIC CHECKS
        if (user.getCreditScore() < product.getMinCreditScore()) {
            isEligible = false;
        }

        if (user.getMonthlyIncome().compareTo(product.getMinIncome()) < 0) {
            isEligible = false;
        }

        if (app.getRequestedTenure() < product.getMinTenure() ||
                app.getRequestedTenure() > product.getMaxTenure()) {
            isEligible = false;
        }

        // 🔹 EMI CALCULATION
        BigDecimal emi = calculateEMI(
                app.getRequestedAmount(),
                product.getInterestRate(),
                app.getRequestedTenure()
        );

        // 🔹 FOIR CALCULATION
        BigDecimal totalObligations = user.getExistingEmis().add(emi);

        BigDecimal foir = totalObligations.divide(
                user.getMonthlyIncome(),
                4,
                RoundingMode.HALF_UP
        );

        if (foir.compareTo(product.getMaxFoir()) > 0) {
            isEligible = false;
        }

        // 🔹 RISK SCORE (0 → best, 1 → worst)
        BigDecimal riskScore = calculateRisk(user, foir);

        return EligibilityResult.builder()
                .isEligible(isEligible)
                .emi(emi)
                .foir(foir)
                .riskScore(riskScore)
                .build();
    }

    // ✅ EMI CALCULATION
    private static BigDecimal calculateEMI(BigDecimal principal,
                                           BigDecimal annualRate,
                                           Integer tenureMonths) {

        BigDecimal monthlyRate = annualRate
                .divide(BigDecimal.valueOf(12 * 100), 10, RoundingMode.HALF_UP);

        BigDecimal onePlusRPowerN =
                (BigDecimal.ONE.add(monthlyRate)).pow(tenureMonths);

        BigDecimal numerator = principal.multiply(monthlyRate).multiply(onePlusRPowerN);

        BigDecimal denominator = onePlusRPowerN.subtract(BigDecimal.ONE);

        return numerator.divide(denominator, 2, RoundingMode.HALF_UP);
    }

    // ✅ RISK CALCULATION
    private static BigDecimal calculateRisk(User user, BigDecimal foir) {

        BigDecimal creditRisk;

        if (user.getCreditScore() >= 750) {
            creditRisk = BigDecimal.valueOf(0.1);
        } else if (user.getCreditScore() >= 700) {
            creditRisk = BigDecimal.valueOf(0.3);
        } else if (user.getCreditScore() >= 650) {
            creditRisk = BigDecimal.valueOf(0.6);
        } else {
            creditRisk = BigDecimal.valueOf(0.9);
        }

        // Combine FOIR + credit risk
        return creditRisk.add(foir).divide(BigDecimal.valueOf(2), 4, RoundingMode.HALF_UP);
    }
}