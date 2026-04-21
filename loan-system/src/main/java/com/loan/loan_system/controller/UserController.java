package com.loan.loan_system.controller;

import com.loan.loan_system.dto.UserRequestDTO;
import com.loan.loan_system.entity.User;
import com.loan.loan_system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public User createUser(@RequestBody UserRequestDTO request) {
        return userService.createUser(request);
    }
}