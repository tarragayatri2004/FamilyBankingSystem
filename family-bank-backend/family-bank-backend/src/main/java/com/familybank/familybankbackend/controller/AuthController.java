package com.familybank.familybankbackend.controller;

import com.familybank.familybankbackend.dto.RegisterRequest;
import com.familybank.familybankbackend.dto.RegisterResponse;
import com.familybank.familybankbackend.service.AuthService;
import org.springframework.web.bind.annotation.*;
import com.familybank.familybankbackend.dto.LoginRequest;
import com.familybank.familybankbackend.dto.LoginResponse;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public RegisterResponse register(
            @RequestBody RegisterRequest request) {

        return authService.register(request);
    }
    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request) {

        return authService.login(request);
    }
}