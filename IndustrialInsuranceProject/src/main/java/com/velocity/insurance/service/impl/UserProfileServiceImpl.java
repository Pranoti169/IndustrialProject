package com.velocity.insurance.service.impl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.velocity.insurance.dto.ApiResponse;
import com.velocity.insurance.dto.UpdateProfileRequest;
import com.velocity.insurance.entity.UserProfile;
import com.velocity.insurance.exception.DuplicateResourceException;
import com.velocity.insurance.repository.UserProfileRepository;
import com.velocity.insurance.exception.ResourceNotFoundException;
import com.velocity.insurance.service.UserProfileService;
@Service
public class UserProfileServiceImpl implements UserProfileService {
	private final UserProfileRepository userProfileRepository;
	public UserProfileServiceImpl(UserProfileRepository userProfileRepository) {
		this.userProfileRepository=userProfileRepository;
	}
	@Override
	public ApiResponse updateUserProfile(UpdateProfileRequest request) {
		UserProfile profile = userProfileRepository.findByUserId(request.getUserId())
				.filter(p->!p.isDeleted())
				.orElseThrow(()->new ResourceNotFoundException(
						"User profile not found for userId"+request.getUserId()));
		
		if(request.getPhone()!=null&&!request.getPhone().isBlank()) {
			boolean phoneTaken=userProfileRepository.existsByPhoneAndUserIdNot(
					request.getPhone().trim(),request.getUserId());
			if(phoneTaken) {
				throw new DuplicateResourceException("Phone number is already in use");
			}
			profile.setPhone(request.getPhone().trim());
		}
		if(request.getGender()!=null&&!request.getGender().isBlank()) {
			profile.setGender(request.getGender().trim());
		}
		userProfileRepository.save(profile);
		return new ApiResponse("Success","Profile updated successfully");
	}
}
		
			
	
