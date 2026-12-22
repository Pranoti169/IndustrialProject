package com.velocity.insurance.restcontroller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import com.velocity.insurance.dto.ForgotPasswordRequest;
import com.velocity.insurance.dto.ForgotPasswordResponse;
import com.velocity.insurance.dto.RegisterUserRequest;
import com.velocity.insurance.dto.RegisterUserResponse;
import com.velocity.insurance.service.PasswordResetService;
import com.velocity.insurance.service.UserDataService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserDataService userService;
    private final PasswordResetService passwordResetService;

    public AuthController(UserDataService userService,
                          PasswordResetService passwordResetService) {
        this.userService = userService;
        this.passwordResetService = passwordResetService;
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterUserResponse> registerUser(
            @Valid @RequestBody RegisterUserRequest request) {
        var user = userService.registerUser(
                request.getName(), request.getEmail(), request.getPassword());
        return ResponseEntity.status(HttpStatus.CREATED).body(
                new RegisterUserResponse("SUCCESS", "User registered successfully", user.getId()));
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<ForgotPasswordResponse> forgotPassword(
            @Valid @RequestBody ForgotPasswordRequest request) {
        String token = passwordResetService.generateResetToken(request.getEmail());
        return ResponseEntity.ok(new ForgotPasswordResponse(
                "SUCCESS", "Reset token generated successfully", token));
    }
}
