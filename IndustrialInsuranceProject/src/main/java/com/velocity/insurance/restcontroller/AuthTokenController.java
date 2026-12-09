package com.velocity.insurance.restcontroller;

import java.util.Map;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.velocity.insurance.entity.AuthToken;
import com.velocity.insurance.service.AuthTokenService;

@RestController
@RequestMapping("/api/auth")
public class AuthTokenController {

	private final AuthTokenService authTokenService;

	public AuthTokenController(AuthTokenService authTokenService) {
		this.authTokenService = authTokenService;
	}

	@PostMapping("/refresh-token")
	public ResponseEntity<?> refreshToken(@RequestBody(required = false) Map<String, String> request) {
		String refreshToken = request == null ? null : request.get("refreshToken");
		if (refreshToken == null || refreshToken.isBlank()) {
			return ResponseEntity.badRequest().body(Map.of("error", "refreshToken is required"));
		}

		try {
			String newAccessToken = UUID.randomUUID().toString();
			AuthToken updated = authTokenService.refreshAccessToken(refreshToken.trim(), newAccessToken);
			return ResponseEntity.ok(Map.of(
					"token", updated.getToken(),
					"refreshToken", updated.getRefreshToken(),
					"expiry", updated.getExpiry().toString()));
		} catch (RuntimeException ex) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", ex.getMessage()));
		}
	}
}