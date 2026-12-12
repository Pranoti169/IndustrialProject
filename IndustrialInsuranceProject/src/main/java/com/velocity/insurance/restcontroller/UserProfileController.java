package com.velocity.insurance.restcontroller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.velocity.insurance.dto.ApiResponse;
import com.velocity.insurance.dto.UpdateProfileRequest;
import com.velocity.insurance.service.UserProfileService;
import com.velocity.insurance.dto.UpdateProfileRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/users")
public class UserProfileController{
	private final UserProfileService userProfileService;
	public UserProfileController(UserProfileService userProfileService) {
		this.userProfileService=userProfileService;
	}
	@PutMapping("/profile")
	public ResponseEntity<ApiResponse> updateProfile(@Valid @RequestBody UpdateProfileRequest request){
		ApiResponse response= userProfileService.updateUserProfile(request);
		return ResponseEntity.ok(response);
	}
}
