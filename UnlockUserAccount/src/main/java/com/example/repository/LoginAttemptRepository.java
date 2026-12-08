package com.example.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.LoginAttempt;

public interface LoginAttemptRepository
	        extends JpaRepository<LoginAttempt, Long> {

	    Optional<LoginAttempt> findByUserId(Long userId);
}


