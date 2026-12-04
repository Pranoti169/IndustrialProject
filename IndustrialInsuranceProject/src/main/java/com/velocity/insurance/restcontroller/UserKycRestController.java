package com.velocity.insurance.restcontroller;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.velocity.insurance.entity.KycDetails;
import com.velocity.insurance.entity.User;
import com.velocity.insurance.service.KycService;
import com.velocity.insurance.service.UserService;

@RestController
public class UserKycRestController {
	@Autowired
	private KycService kycService;
	@Autowired
	private UserService userService;
	
	@PostMapping("/createUser")
	public ResponseEntity<User> creatUser(@RequestBody User user) {
		return new ResponseEntity<>(userService.creatUser(user), HttpStatus.CREATED);
	}
	
	@PostMapping("/submitKyc")
	public ResponseEntity<Map<String, Object>> submitKyc(@RequestBody KycDetails kyc) {
		KycDetails saved = kycService.submitKyc(kyc);
		User user = userService.getUserById(saved.getUserId());
		
		Map<String, Object> userMap = new LinkedHashMap<>();
		userMap.put("id", user.getUserId());
		userMap.put("name", user.getFullName());
		userMap.put("email", user.getEmail());
		
		Map<String, Object> kycMap = new LinkedHashMap<>();
		kycMap.put("kycId", saved.getId());
		kycMap.put("userId", saved.getUserId());
		kycMap.put("aadhaarNumber", saved.getAadhaarNumber());
		kycMap.put("panNumber", saved.getPanNumber());
		kycMap.put("documentId", saved.getDocumentId());
		
		Map<String, Object> response = new LinkedHashMap<>();
		response.put("status", "SUCCESS");
		response.put("message", "KYC details submitted successfully");
		response.put("user", userMap);
		response.put("kyc", kycMap);
		
		return new ResponseEntity<>(response, HttpStatus.CREATED);
		
	}

	
	
}
