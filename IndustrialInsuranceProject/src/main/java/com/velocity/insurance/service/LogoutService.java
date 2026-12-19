package com.velocity.insurance.service;

import com.velocity.insurance.dto.LogoutResponse;

public interface LogoutService {
	LogoutResponse logout(String token);
}
