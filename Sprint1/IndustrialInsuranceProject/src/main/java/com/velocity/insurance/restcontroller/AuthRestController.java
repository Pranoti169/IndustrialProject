package com.velocity.insurance.restcontroller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.velocity.insurance.dto.ApiResponse;
import com.velocity.insurance.dto.LoginRequest;
import com.velocity.insurance.dto.LoginResponse;
import com.velocity.insurance.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthRestController {

	private final AuthService authService;

	public AuthRestController(AuthService authService) {
		this.authService = authService;
	}

	// POST http://localhost:8081/api/v1/auth/login
	@PostMapping("/login")
	public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody LoginRequest request) {
		LoginResponse loginResponse = authService.login(request);
		return ResponseEntity.ok(ApiResponse.success(loginResponse));
	}

}
