package org.example.resfullapiite.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.resfullapiite.dto.authdto.RegisterRequest;
import org.example.resfullapiite.dto.authdto.RegisterResponse;
import org.example.resfullapiite.service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthRestRestController{
    private final AuthService authService;


    @PostMapping("/register")
    public RegisterResponse register(@Valid @RequestBody RegisterRequest registerRequest) {
        return authService.register(registerRequest);
    }
}


