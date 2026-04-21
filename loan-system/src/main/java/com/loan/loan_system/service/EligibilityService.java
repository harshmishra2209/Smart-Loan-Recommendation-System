package com.loan.loan_system.service;

import com.loan.loan_system.dto.EligibilityResponseDTO;
import com.loan.loan_system.engine.EligibilityEngine;
import com.loan.loan_system.entity.*;
import com.loan.loan_system.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Arrays;

@Service
@RequiredArgsConstructor
public class EligibilityService {

    private final UserRepository userRepository;
    private final LoanProductRepository loanProductRepository;
    private final LoanApplicationRepository loanApplicationRepository;
    private final EligibilityResultRepository eligibilityResultRepository;

    public EligibilityResponseDTO checkEligibility(Long userId,
                                                   Long productId,
                                                   LoanApplication application) {

        User user = userRepository.findById(userId).orElseThrow();
        LoanProduct product = loanProductRepository.findById(productId).orElseThrow();

        application.setUser(user);
        application.setLoanProduct(product);
        application.setCreatedAt(LocalDateTime.now());
        application.setStatus(ApplicationStatus.PENDING);

        LoanApplication savedApp = loanApplicationRepository.save(application);

        EligibilityResult result =
                EligibilityEngine.evaluate(user, product, savedApp);

        result.setCreatedAt(LocalDateTime.now());

        EligibilityResult savedResult = eligibilityResultRepository.save(result);

        return mapToDTO(savedResult);
    }

    private EligibilityResponseDTO mapToDTO(EligibilityResult result) {

        return EligibilityResponseDTO.builder()
                .eligible(result.getIsEligible())
                .approvedAmount(result.getApprovedAmount())
                .maxEligibleLoan(result.getMaxEligibleLoan())
                .emi(result.getEmi())
                .interestRate(result.getInterestRate())
                .foir(result.getFoir())
                .riskScore(result.getRiskScore())
                .reasons(Arrays.asList(result.getReasons().split(", ")))
                .message(result.getMessage())
                .build();
    }
}