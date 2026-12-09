package com.velocity.insurance.service.impl;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.velocity.insurance.entity.AuthToken;
import com.velocity.insurance.entity.User;
import com.velocity.insurance.repository.AuthTokenRepository;
import com.velocity.insurance.service.AuthTokenService;

@Service
@Transactional
public class AuthTokenServiceImpl implements AuthTokenService {

	private static final long REFRESH_TOKEN_VALIDITY_DAYS = 7L;

	private final AuthTokenRepository authTokenRepository;

	public AuthTokenServiceImpl(AuthTokenRepository authTokenRepository) {
		this.authTokenRepository = authTokenRepository;
	}

	@Override
	public AuthToken createAuthToken(User user, String token, String refreshToken) {
		AuthToken authToken = new AuthToken();
		authToken.setUser(user);
		authToken.setToken(token);
		authToken.setRefreshToken(refreshToken);
		authToken.setExpiry(LocalDateTime.now().plusDays(REFRESH_TOKEN_VALIDITY_DAYS));
		return authTokenRepository.save(authToken);
	}

	@Override
	public AuthToken verifyAndGetByRefreshToken(String refreshToken) {
		AuthToken authToken = authTokenRepository.findByRefreshToken(refreshToken)
				.orElseThrow(() -> new RuntimeException("Invalid refresh token"));

		if (authToken.getExpiry().isBefore(LocalDateTime.now())) {
			authTokenRepository.delete(authToken);
			throw new RuntimeException("Refresh token has expired");
		}
		return authToken;
	}

	@Override
	public AuthToken refreshAccessToken(String refreshToken, String newToken) {
		AuthToken authToken = verifyAndGetByRefreshToken(refreshToken);
		authToken.setToken(newToken);
		authToken.setExpiry(LocalDateTime.now().plusDays(REFRESH_TOKEN_VALIDITY_DAYS));
		return authTokenRepository.save(authToken);
	}

	@Override
	public void deleteByUser(User user) {
		authTokenRepository.deleteByUser(user);
	}
}