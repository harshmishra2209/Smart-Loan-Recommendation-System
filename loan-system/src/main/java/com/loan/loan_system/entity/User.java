package com.loan.loan_system.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(unique = true, nullable = false)
    private String phone;

    private Integer age;


    @Enumerated(EnumType.STRING)
    private Role role;

    @Column(nullable = false)
    private String password;


    @Enumerated(EnumType.STRING)
    private EmploymentType employmentType;

    private BigDecimal monthlyIncome;

    private BigDecimal existingEmis;

    private String city;

    private Integer creditScore;

    private LocalDateTime createdAt;
}