package com.velocity.insurance.service;

import com.velocity.insurance.entity.AuthToken;
import com.velocity.insurance.entity.User;

public interface AuthTokenService {

	AuthToken createAuthToken(User user, String token, String refreshToken);

	AuthToken refreshAccessToken(String refreshToken, String newToken);

	AuthToken verifyAndGetByRefreshToken(String refreshToken);

	void deleteByUser(User user);
}