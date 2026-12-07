package com.velocity.insurance.service;

import com.velocity.insurance.dto.LoginRequest;
import com.velocity.insurance.dto.LoginResponse;

public interface AuthService {

	LoginResponse login(LoginRequest request);

}
