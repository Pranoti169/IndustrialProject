package com.velocity.insurance.service.impl;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Base64;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.velocity.insurance.entity.PasswordResetToken;
import com.velocity.insurance.entity.UserData;
import com.velocity.insurance.repository.PasswordResetTokenRepository;
import com.velocity.insurance.repository.UserDataRepository;
import com.velocity.insurance.service.PasswordResetService;

@Service
public class PasswordResetServiceImpl implements PasswordResetService {

    private final UserDataRepository userRepository;
    private final PasswordResetTokenRepository tokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final SecureRandom secureRandom = new SecureRandom();

    public PasswordResetServiceImpl(UserDataRepository userRepository,
                                    PasswordResetTokenRepository tokenRepository,
                                    PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.tokenRepository = tokenRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public String generateResetToken(String email) {
        String normalizedEmail = email.trim().toLowerCase();
        UserData user = userRepository.findByEmail(normalizedEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        byte[] randomBytes = new byte[32];
        secureRandom.nextBytes(randomBytes);
        String rawToken = Base64.getUrlEncoder().withoutPadding()
                .encodeToString(randomBytes);
        String tokenHash = sha256(rawToken);

        // The entity uses a one-to-one relationship: replace any previous token.
        tokenRepository.findByUser_Id(user.getId()).ifPresent(oldToken -> {
            tokenRepository.delete(oldToken);
            tokenRepository.flush();
        });

        // Store only the SHA-256 hash in both existing token columns.
        // The raw token is returned once to the caller and is never stored.
        PasswordResetToken resetToken = new PasswordResetToken(
                tokenHash,
                tokenHash,
                user,
                LocalDateTime.now().plusMinutes(15));

        tokenRepository.save(resetToken);
        return rawToken; // Returned for local Postman testing; email it in production.
    }

    @Override
    @Transactional
    public void resetPassword(String token, String newPassword) {
        String tokenHash = sha256(token);
        PasswordResetToken resetToken = tokenRepository.findByTokenHash(tokenHash)
                .orElseThrow(() -> new IllegalArgumentException("Invalid reset token"));

        if (resetToken.isUsed()) {
            throw new IllegalArgumentException("Token has already been used");
        }
        if (!resetToken.getExpiryDate().isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Reset token has expired");
        }

        UserData user = resetToken.getUser();
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);

        resetToken.setUsed(true);
        tokenRepository.save(resetToken);
    }

    private String sha256(String value) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(value.getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder(hash.length * 2);
            for (byte b : hash) {
                hex.append(String.format("%02x", b));
            }
            return hex.toString();
        } catch (NoSuchAlgorithmException ex) {
            throw new IllegalStateException("SHA-256 is not available", ex);
        }
    }
}
