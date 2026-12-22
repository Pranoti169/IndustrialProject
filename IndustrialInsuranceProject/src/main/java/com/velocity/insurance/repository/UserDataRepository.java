package com.velocity.insurance.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.velocity.insurance.entity.UserData;

	public interface UserDataRepository extends JpaRepository<UserData, Long> {

	   public Optional<UserData> findByEmail(String email);
	  
	}