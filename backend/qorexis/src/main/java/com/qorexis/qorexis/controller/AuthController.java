package com.qorexis.qorexis.controller;

import com.qorexis.qorexis.dto.LoginRequest;
import com.qorexis.qorexis.dto.LoginResponse;
import com.qorexis.qorexis.dto.RegisterRequest;
import com.qorexis.qorexis.entity.User;
import com.qorexis.qorexis.service.UserService;
import jakarta.validation.Valid;
import com.qorexis.qorexis.common.ApiResponse;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ApiResponse<User> registerUser(@Valid @RequestBody RegisterRequest request) {

        User user = userService.registerUser(request);

        return new ApiResponse<>(
            true,
            "User registered successfully",
            user
        );
    }

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest request) {

        LoginResponse response = userService.loginUser(request);

        return new ApiResponse<>(
            true,
            "Login successful",
            response
        );
    }
}