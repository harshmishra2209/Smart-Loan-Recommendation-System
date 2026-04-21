package com.loan.loan_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.loan.loan_system.entity.EligibilityResult;


public interface EligibilityResultRepository extends JpaRepository<EligibilityResult, Long> {
}