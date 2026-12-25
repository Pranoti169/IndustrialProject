package com.velocity.insurance.service.impl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.velocity.insurance.entity.UserData;
import com.velocity.insurance.repository.UserDataRepository;
import com.velocity.insurance.service.UserDataService;

@Service
public class UserDataServiceImpl implements UserDataService {

    private final UserDataRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserDataServiceImpl(UserDataRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public UserData registerUser(String name, String email, String rawPassword) {
        String normalizedEmail = email.trim().toLowerCase();
        if (userRepository.findByEmail(normalizedEmail).isPresent()) {
            throw new IllegalArgumentException("Email is already registered");
        }

        UserData user = new UserData();
        user.setName(name.trim());
        user.setEmail(normalizedEmail);
        user.setPassword(passwordEncoder.encode(rawPassword));
        return userRepository.save(user);
    }
}
