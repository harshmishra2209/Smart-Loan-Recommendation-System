package com.loan.loan_system.controller;

import com.loan.loan_system.dto.RecommendationResponseDTO;
import com.loan.loan_system.service.RecommendationService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/recommendations")
@RequiredArgsConstructor
public class RecommendationController {

    private final RecommendationService recommendationService;

    @GetMapping
    public List<RecommendationResponseDTO> getRecommendations(
            @RequestParam BigDecimal amount,
            @RequestParam Integer tenure) {

        return recommendationService.recommend(amount, tenure);
    }
}