package com.velocity.insurance.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.velocity.insurance.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

	// Spring Data builds the SQL from the method name: select * from users where lower(email) = lower(?)
	Optional<User> findByEmailIgnoreCase(String email);

	boolean existsByEmailIgnoreCase(String email);

}
