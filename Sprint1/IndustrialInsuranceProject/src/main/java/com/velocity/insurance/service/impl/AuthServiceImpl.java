package com.velocity.insurance.service.impl;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.velocity.insurance.dto.LoginRequest;
import com.velocity.insurance.dto.LoginResponse;
import com.velocity.insurance.entity.AuthToken;
import com.velocity.insurance.entity.User;
import com.velocity.insurance.entity.UserStatus;
import com.velocity.insurance.exception.AuthException;
import com.velocity.insurance.repository.AuthTokenRepository;
import com.velocity.insurance.repository.UserRepository;
import com.velocity.insurance.service.AuthService;
import com.velocity.insurance.util.JwtUtil;

/**
 * Data flow: Validate Credentials -> Generate Token -> Save Token -> Response
 */
@Service
public class AuthServiceImpl implements AuthService {

	private final UserRepository userRepository;
	private final AuthTokenRepository authTokenRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtUtil jwtUtil;

	public AuthServiceImpl(UserRepository userRepository, AuthTokenRepository authTokenRepository,
			PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
		this.userRepository = userRepository;
		this.authTokenRepository = authTokenRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtUtil = jwtUtil;
	}

	@Override
	@Transactional
	public LoginResponse login(LoginRequest request) {

		// 1. Validate credentials (same error for "no such email" and "wrong password")
		User user = userRepository.findByEmailIgnoreCase(request.getEmail().trim())
				.orElseThrow(AuthServiceImpl::invalidCredentials);

		if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
			throw invalidCredentials();
		}

		// 2. Only ACTIVE users may log in
		if (user.getStatus() != UserStatus.ACTIVE) {
			throw new AuthException("AUTH_002", "User account is not active", HttpStatus.FORBIDDEN);
		}

		// 3. Generate the token
		Date issuedAt = new Date();
		Date expiry = new Date(issuedAt.getTime() + jwtUtil.getExpirationMs());
		String token = jwtUtil.generateToken(user.getId(), user.getRole().name(), issuedAt, expiry);

		// 4. Save the token (auth_tokens.user_id -> users.id)
		AuthToken authToken = new AuthToken();
		authToken.setToken(token);
		authToken.setUser(user);
		authToken.setIssuedAt(LocalDateTime.ofInstant(issuedAt.toInstant(), ZoneId.systemDefault()));
		authToken.setExpiresAt(LocalDateTime.ofInstant(expiry.toInstant(), ZoneId.systemDefault()));
		authToken.setRevoked(false);
		authTokenRepository.save(authToken);

		// 5. Response
		return new LoginResponse(token, user.getId());
	}

	private static AuthException invalidCredentials() {
		return new AuthException("AUTH_003", "Invalid credentials", HttpStatus.UNAUTHORIZED);
	}

}
