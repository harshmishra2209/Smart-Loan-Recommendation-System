package com.loan.loan_system.service;

import com.loan.loan_system.dto.RecommendationResponseDTO;
import com.loan.loan_system.engine.EligibilityEngine;
import com.loan.loan_system.entity.*;
import com.loan.loan_system.repository.*;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationService {

    private final UserRepository userRepository;
    private final LoanProductRepository loanProductRepository;

    public List<RecommendationResponseDTO> recommend(BigDecimal amount,
                                                     Integer tenure) {

        // ✅ GET USER FROM JWT
        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<LoanProduct> products = loanProductRepository.findAll();

        List<RecommendationResponseDTO> recommendations = new ArrayList<>();

        for (LoanProduct product : products) {

            LoanApplication tempApp = LoanApplication.builder()
                    .requestedAmount(amount)
                    .requestedTenure(tenure)
                    .build();

            EligibilityResult result =
                    EligibilityEngine.evaluate(user, product, tempApp);

            BigDecimal score = calculateScore(result);

            recommendations.add(
                    RecommendationResponseDTO.builder()
                            .loanName(product.getName())
                            .eligible(result.getIsEligible())
                            .emi(result.getEmi())
                            .interestRate(product.getInterestRate())
                            .score(score)
                            .build()
            );
        }

        // ✅ SORT BEST FIRST
        recommendations.sort(
                Comparator.comparing(RecommendationResponseDTO::getScore).reversed()
        );

        return recommendations;
    }

    private BigDecimal calculateScore(EligibilityResult result) {

        if (!result.getIsEligible()) {
            return BigDecimal.ZERO;
        }

        BigDecimal emiScore = BigDecimal.ONE
                .divide(result.getEmi(), 6, BigDecimal.ROUND_HALF_UP);

        BigDecimal riskScore = BigDecimal.ONE
                .subtract(result.getRiskScore());

        return emiScore.add(riskScore);
    }
}