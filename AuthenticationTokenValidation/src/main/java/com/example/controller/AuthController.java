package com.example.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.dto.AuthRequest;
import com.example.dto.AuthResponse;
import com.example.service.AuthService;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/validate-token")
    public ResponseEntity<AuthResponse> validateToken(
            @RequestBody AuthRequest request) {

        System.out.println("Controller Token: " + request.getToken());

        AuthResponse response =
                authService.validateToken(request.getToken());

        return ResponseEntity.ok(response);
    }
}