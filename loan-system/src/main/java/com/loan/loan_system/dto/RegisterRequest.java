package com.loan.loan_system.dto;

import com.loan.loan_system.entity.EmploymentType;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class RegisterRequest {

    private String fullName;
    private String email;
    private String phone;
    private Integer age;
    private EmploymentType employmentType;

    private BigDecimal monthlyIncome;
    private BigDecimal existingEmis;

    private String city;
    private Integer creditScore;

    private String password;
}