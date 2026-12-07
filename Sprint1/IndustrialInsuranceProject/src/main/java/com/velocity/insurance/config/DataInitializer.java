package com.velocity.insurance.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.velocity.insurance.entity.Role;
import com.velocity.insurance.entity.User;
import com.velocity.insurance.entity.UserStatus;
import com.velocity.insurance.repository.UserRepository;

/**
 * There is no "register" API in this sprint (users are "already registered"),
 * so a few sample users are inserted at startup to make the login API testable.
 * Switch off with app.seed.enabled=false in application.properties.
 */
@Component
@ConditionalOnProperty(name = "app.seed.enabled", havingValue = "true")
public class DataInitializer implements CommandLineRunner {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public void run(String... args) {
		createIfMissing("Jeevan Kumar", "jeevan@gmail.com", "Password@123", Role.USER, UserStatus.ACTIVE);
		createIfMissing("Admin User", "admin@gmail.com", "Admin@123", Role.ADMIN, UserStatus.ACTIVE);
		createIfMissing("Inactive User", "inactive@gmail.com", "Password@123", Role.USER, UserStatus.INACTIVE);
	}

	private void createIfMissing(String fullName, String email, String rawPassword, Role role, UserStatus status) {
		if (userRepository.existsByEmailIgnoreCase(email)) {
			return;
		}
		User user = new User();
		user.setFullName(fullName);
		user.setEmail(email);
		user.setPassword(passwordEncoder.encode(rawPassword));
		user.setRole(role);
		user.setStatus(status);
		userRepository.save(user);
	}

}
