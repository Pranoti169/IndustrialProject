package com.velocity.insurance.service.impl;

import org.springframework.stereotype.Service;

import com.velocity.insurance.dto.LogoutResponse;
import com.velocity.insurance.entity.AuthToken;
import com.velocity.insurance.repository.AuthTokenRepository;
import com.velocity.insurance.service.LogoutService;

@Service
public class LogoutServiceImpl implements LogoutService {

    private final AuthTokenRepository authTokenRepository;

    public LogoutServiceImpl(AuthTokenRepository authTokenRepository) {
        this.authTokenRepository = authTokenRepository;
    }

    @Override
    public LogoutResponse logout(String token) {

        AuthToken authToken = authTokenRepository
                .findByToken(token)
                .orElse(null);

        if (authToken == null) {
            return new LogoutResponse("ERROR", "Invalid token");
        }

        authTokenRepository.delete(authToken);

        return new LogoutResponse("SUCCESS", "Logged out successfully");
    }
}