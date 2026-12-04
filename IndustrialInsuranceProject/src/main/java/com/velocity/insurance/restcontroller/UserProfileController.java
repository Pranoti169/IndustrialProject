
package com.velocity.insurance.restcontroller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.velocity.insurance.service.UserProfileService;
import com.velocity.insurance.entity.UserProfile;

@RestController
@RequestMapping("/api/v1/users/profile")
public class UserProfileController {

    private final UserProfileService userProfileService;

    public UserProfileController(UserProfileService userProfileService) {
        this.userProfileService = userProfileService;
    }

    // CREATE USER PROFILE
    @PostMapping
    public ResponseEntity<Object> createUserProfile(
            @RequestBody UserProfile userProfile) {

        userProfileService.createUserProfile(userProfile);

        Map<String, Object> response = new HashMap<>();

        response.put("status", "SUCCESS");
        response.put("message", "User profile created successfully");

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // DELETE USER PROFILE
    @DeleteMapping("/{userId}")
    public ResponseEntity<Object> deleteUserProfile(
            @PathVariable Long userId) {

        userProfileService.softDeleteUserProfile(userId);

        Map<String, Object> response = new HashMap<>();

        response.put("status", "SUCCESS");
        response.put("message", "User profile deleted successfully");

        return ResponseEntity.ok(response);
    }
}
