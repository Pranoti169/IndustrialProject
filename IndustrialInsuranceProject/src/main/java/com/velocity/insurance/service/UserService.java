package com.velocity.insurance.service;

import com.velocity.insurance.entity.User;


public interface UserService {

	public User saveUser(User user); 
	public User getUserByFullName(String fullName);
	public User getUserByEmail(String email);
	public User getUserByMobileNo(long mobileNumber);
	public User getUserByPanNumber(String panNumber);
	public User creatUser(User user);
	public User getUserById(Integer id);
	
	

}
