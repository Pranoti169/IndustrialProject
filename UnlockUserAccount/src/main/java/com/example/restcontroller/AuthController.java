package com.example.restcontroller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import com.example.dto.UnlockAccountRequest;
import com.example.response.ApiResponse;
import com.example.service.AuthService;

	@RestController
	@RequestMapping("/api/v1/auth")
	public class AuthController {

	    private final AuthService authService;

	    public AuthController(AuthService authService) {
	        this.authService = authService;
	    }

	    @PostMapping("/unlock-account")
	    public ResponseEntity<ApiResponse> unlockAccount(
	            @Valid @RequestBody UnlockAccountRequest request) {

	        authService.unlockAccount(request.getUserId());

	        ApiResponse response = new ApiResponse(
	                "SUCCESS",
	                "User account unlocked successfully"
	        );

	        return ResponseEntity.status(HttpStatus.OK).body(response);
	    }

}
