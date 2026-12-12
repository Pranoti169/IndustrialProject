package com.velocity.insurance.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.velocity.insurance.entity.UserProfile;

public interface UserProfileRepository extends CrudRepository<UserProfile, Long> {
    Optional<UserProfile> findByUserId(Long userId);
    boolean existsByPhoneAndUserIdNot(String phone, Long userId);
}