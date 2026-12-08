package com.example.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.example.dto.AuthResponse;
import com.example.entity.AuthToken;
import com.example.repository.AuthTokenRepository;
@Service
public class AuthService {

    private final AuthTokenRepository repository;

    public AuthService(AuthTokenRepository repository) {
        this.repository = repository;
    }

    public AuthResponse validateToken(String token) {

        System.out.println("Received Token: " + token);

        AuthToken authToken = repository.findByToken(token)
                .orElse(null);

        if (authToken == null) {
            System.out.println("TOKEN NOT FOUND IN DATABASE");
            throw new RuntimeException("AUTH_007");
        }

        System.out.println("Token Found: " + authToken.getToken());
        System.out.println("Expiry Date: " + authToken.getExpiryDate());
        System.out.println("Current Date: " + LocalDateTime.now());

        if (authToken.getExpiryDate() == null ||
                !authToken.getExpiryDate().isAfter(LocalDateTime.now())) {

            System.out.println("TOKEN IS EXPIRED");

            throw new RuntimeException("AUTH_007");
        }

        System.out.println("TOKEN IS VALID");

        return new AuthResponse(
                "SUCCESS",
                new AuthResponse.Data(true, authToken.getUserId())
        );
    }
}