package com.example.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.entity.LoginAttempt;
import com.example.repository.LoginAttemptRepository;

	@Service
	public class AuthService {

	    private final LoginAttemptRepository loginAttemptRepository;

	    public AuthService(LoginAttemptRepository loginAttemptRepository) {
	        this.loginAttemptRepository = loginAttemptRepository;
	    }

	    @Transactional
	    public void unlockAccount(Long userId) {

	        // Find login attempts using user ID
	        LoginAttempt loginAttempt = loginAttemptRepository
	                .findByUserId(userId)
	                .orElseThrow(() ->
	                    new RuntimeException(
	                        "Login attempts record not found for user ID: " + userId
	                    )
	                );

	        // Unlock account
	        loginAttempt.setLocked(false);

	        // Reset failed login attempts
	        loginAttempt.setAttemptCount(0);

	        // Save updated record
	        loginAttemptRepository.save(loginAttempt);
	    }

}
