package com.velocity.insurance.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.velocity.insurance.entity.User;
import com.velocity.insurance.service.UserService;

@RestController
public class UserSearchCriteriaRestController {

	@Autowired 
	private UserService userService; 
	
<<<<<<< HEAD
	/*@GetMapping("/getMessage")
	public String getMessage() {
		return MessageUtil.upperCaseMessage("Hello, " + "\n" + "01st August 2026 Java Full Stack Development Batch");
	}*/
	

	    @GetMapping("/userSearchCriteria/getMessage")
	    public String getMessage() {
	        return "User Search Criteria Controller";
	    }
	
=======
>>>>>>> c235c39f9f9443b12d09966b9f194a26ceb16092
	
	@PostMapping("/saveUser") 
	public User saveUser(@RequestBody User user) { 
		User user1 = userService.saveUser(user); 
		return user1; 
	}
	
	@GetMapping("/getUserByFullName/{fullName}") 
	public User getUserByFullName(@PathVariable("fullName") String fullName) { 
		User user = userService.getUserByFullName(fullName); 
		return user; 
	} 
	
	@GetMapping("/getUserByEmail/{email}") 
	public User getUserByEmail(@PathVariable("email") String email) { 
		User user = userService.getUserByEmail(email);
		return user; 
	} 
	
	@GetMapping("/getUserByPanNumber/{panNumber}") 
	public User getUserByPanNumber(@PathVariable("panNumber") String panNumber) { 
		User user = userService.getUserByPanNumber(panNumber);
		return user; 
	} 
	
	@GetMapping("/getUserByMobileNo/{mobileNo}") 
	public User getUserByMobileNo(@PathVariable("mobileNo") long mobileNumber) { 
		User user = userService.getUserByMobileNo(mobileNumber);
		return user; 
	} 
}
