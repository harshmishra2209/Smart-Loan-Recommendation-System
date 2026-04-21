package com.loan.loan_system.dto;

import com.loan.loan_system.entity.EmploymentType;
import lombok.Data;

@Data
public class UserRequestDTO {

    private String fullName;
    private String email;
    private String phone;

    private Integer age;
    private EmploymentType employmentType;

    private Double monthlyIncome;
    private Double existingEmis;

    private String city;
    private Integer creditScore;
}