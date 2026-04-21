package com.loan.loan_system.controller;

import com.loan.loan_system.dto.LoanProductRequestDTO;
import com.loan.loan_system.entity.LoanProduct;
import com.loan.loan_system.service.LoanProductService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loan-products")
@RequiredArgsConstructor
public class LoanProductController {

    private final LoanProductService loanProductService;

    // 🔐 ADMIN ONLY
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<LoanProduct> createLoanProduct(
            @Valid @RequestBody LoanProductRequestDTO request) {

        LoanProduct loanProduct = loanProductService.createLoanProduct(request);
        return ResponseEntity.ok(loanProduct);
    }
}