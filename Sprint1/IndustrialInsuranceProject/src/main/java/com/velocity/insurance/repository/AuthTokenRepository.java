package com.velocity.insurance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.velocity.insurance.entity.AuthToken;

public interface AuthTokenRepository extends JpaRepository<AuthToken, Long> {

	boolean existsByTokenAndRevokedFalse(String token);

}
