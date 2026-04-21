package com.loan.loan_system.controller;

import com.loan.loan_system.dto.EligibilityResponseDTO;
import com.loan.loan_system.entity.LoanApplication;
import com.loan.loan_system.service.EligibilityService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/eligibility")
@RequiredArgsConstructor
public class EligibilityController {

    private final EligibilityService eligibilityService;

    @PostMapping("/check")
    public EligibilityResponseDTO checkEligibility(
            @RequestParam Long userId,
            @RequestParam Long productId,
            @RequestBody LoanApplication application) {

        return eligibilityService.checkEligibility(userId, productId, application);
    }
}