package com.loan.loan_system.service;

import com.loan.loan_system.dto.UserRequestDTO;
import com.loan.loan_system.entity.Role;
import com.loan.loan_system.entity.User;
import com.loan.loan_system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User createUser(UserRequestDTO request) {

        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setAge(request.getAge());
        user.setEmploymentType(request.getEmploymentType());
        user.setMonthlyIncome(BigDecimal.valueOf(request.getMonthlyIncome()));
        user.setExistingEmis(BigDecimal.valueOf(request.getExistingEmis()));
        user.setCity(request.getCity());
        user.setCreditScore(request.getCreditScore());

        // ✅ ADD THESE
        user.setPassword("1234"); // temporary (we'll hash later)
        user.setRole(Role.USER);  // default role

        user.setCreatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }
}