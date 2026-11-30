package com.velocity.insurance.restcontroller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.velocity.insurance.service.UserProfileService;

@RestController
@RequestMapping("/api/v1/users/profile")
public class UserProfileController {

	private final UserProfileService userProfileService;

	public UserProfileController(UserProfileService userProfileService) {
		this.userProfileService = userProfileService;
	}

	@DeleteMapping("/{userId}")
	public ResponseEntity<Object> deleteUserProfile(@PathVariable Long userId) {
		userProfileService.softDeleteUserProfile(userId);

		Map<String, Object> response = new HashMap<>();
		response.put("status", "SUCCESS");
		response.put("message", "User profile deleted successfully");

		return ResponseEntity.ok(response);
	}
}