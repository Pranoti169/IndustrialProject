package com.velocity.insurance.dto;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
public class UpdateProfileRequest {
	@NotNull(message ="userId is required")
	private Long userId;
	@Pattern(regexp="^[0-9]{10,15}$",message="Invalid Phone Number")
	private String phone;
	@Size(max=10,message="Gender must be at most 10 characters")
	private String gender;
	
	public UpdateProfileRequest() {
	}
	public UpdateProfileRequest(Long userId, String phone,String gender) {
		this.userId=userId;
		this.phone=phone;
		this.gender=gender;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	

}
