package com.velocity.insurance.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.velocity.insurance.entity.AuthToken;
import com.velocity.insurance.entity.User;

@Repository
public interface AuthTokenRepository extends JpaRepository<AuthToken, Long> {

	Optional<AuthToken> findByRefreshToken(String refreshToken);

	Optional<AuthToken> findByToken(String token);

	void deleteByUser(User user);
}