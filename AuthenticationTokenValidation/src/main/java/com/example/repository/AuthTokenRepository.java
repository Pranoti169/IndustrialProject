package com.example.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.AuthToken;

public interface AuthTokenRepository extends JpaRepository<AuthToken, Long>{
	
Optional<AuthToken> findByToken(String token);
}
