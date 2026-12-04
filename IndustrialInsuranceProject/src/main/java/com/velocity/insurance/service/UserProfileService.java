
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

    // CREATE USER PROFILE
    public UserProfile createUserProfile(UserProfile userProfile) {

        // Check whether user profile already exists
        if (userProfileRepository.existsByUserId(userProfile.getUserId())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "User profile already exists"
            );
        }

        return userProfileRepository.save(userProfile);
    }

    // DELETE USER PROFILE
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
