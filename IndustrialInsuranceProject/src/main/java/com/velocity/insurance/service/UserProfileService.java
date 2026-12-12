package com.velocity.insurance.service;
import com.velocity.insurance.dto.ApiResponse;
import com.velocity.insurance.dto.UpdateProfileRequest;
public interface UserProfileService {
	ApiResponse updateUserProfile(UpdateProfileRequest request);

}
