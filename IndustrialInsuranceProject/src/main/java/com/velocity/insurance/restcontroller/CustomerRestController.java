package com.velocity.insurance.restcontroller;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.velocity.insurance.entity.Customer;
import com.velocity.insurance.repository.CustomerRepository;
import com.velocity.insurance.service.CustomerService;

@RestController
public class CustomerRestController {
	@Autowired
	private CustomerService customerService;
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private PasswordEncoder pwdEncoder;
	
	@PostMapping("/Register")
	public ResponseEntity<Map<String, Object>> getRegistration(@RequestBody Customer customer){
		if(customerRepository.findByCustomerId(customer.getCustomerId()) != null) {
			return errorResponse("AUTH_002", "Customer ID already exists", HttpStatus.CONFLICT);
		}
		customer.setPassword(pwdEncoder.encode(customer.getPassword()));
		customer.setFailedAttempts(0);
		customer.setAccountLocked(false);
		customer.setLockTime(null);
		customerRepository.save(customer);
		return successResponse("Customer Register successfully", null, HttpStatus.CREATED);
	}
	@PostMapping("/Login")
	public ResponseEntity<Map<String, Object>> getLoginChecking(@RequestBody Customer customer){
		String customerId = customer.getCustomerId();
		UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(customerId, 
				customer.getPassword());
		try {
			authenticationManager.authenticate(token);
			customerService.loginSucceeded(customerId);
			Map<String, Object> data = new LinkedHashMap<>();
			data.put("customerId", customerId);
			return successResponse("Login successful", data, HttpStatus.OK);
		}catch (LockedException e) {
			return lockedResponse();
		}catch (BadCredentialsException e) {
			boolean locked = customerService.loginFailed(customerId);
			if(locked) {
				return lockedResponse();
			}
			return errorResponse("AUTH_001", "Invalid customerId or password", HttpStatus.UNAUTHORIZED);
		}catch (Exception e) {
			return errorResponse("SYS_500", "Something went wrong. Please try agian later", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@PostMapping("/Unlock")
	public ResponseEntity<Map<String , Object>> unlock(@RequestParam String customerId){
		customerService.unlock(customerId);
		return successResponse("Account unlocked successfully", null,HttpStatus.OK);
	}
	
	public ResponseEntity<Map<String, Object>> lockedResponse(){
		return errorResponse("AUTH_006", "Account locked due to multiple failed attempts", HttpStatus.LOCKED);
	}
	
	private ResponseEntity<Map<String, Object>> errorResponse(String code, String message, HttpStatus status){
		Map<String, Object> body = new LinkedHashMap<>();
		body.put("status", "ERROR");
		body.put("errorCode", code);
		body.put("message", message);
		return new ResponseEntity<>(body, status);
	}
	
	private ResponseEntity<Map<String, Object>> successResponse(String message,Object data, HttpStatus status){
		Map<String, Object> body = new LinkedHashMap<>();
		body.put("status", "SUCCESS");
		body.put("message", message);
		if(data != null) {
			body.put("data", data);
		}
		return new ResponseEntity<>(body, status);
	}
	


}
