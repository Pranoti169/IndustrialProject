package com.velocity.insurance.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.velocity.insurance.entity.UserProfile;
import com.velocity.insurance.repository.UserProfileRepository;

@Service
public class UserProfileService {

	private final UserProfileRepository userProfileRepository;

	public UserProfileService(UserProfileRepository userProfileRepository) {
		this.userProfileRepository = userProfileRepository;
	}

	public void softDeleteUserProfile(Long userId) {
		UserProfile profile = userProfileRepository.findByUserId(userId)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND,
						"User profile not found for userId: " + userId
				));

		profile.setDeleted(true);
		userProfileRepository.save(profile);
	}
}