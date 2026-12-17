package com.velocity.insurance.service;

import java.time.LocalDateTime;
import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.velocity.insurance.entity.Customer;
import com.velocity.insurance.repository.CustomerRepository;

@Service
public class CustomerService implements UserDetailsService {
	private static final int MAX_ATTEMPTS = 5;
	private static final long LOCK_MINUTES = 15;
	@Autowired
	private CustomerRepository customerRepository;

	@Override
	public UserDetails loadUserByUsername(String customerId) throws UsernameNotFoundException {
		Customer customer= customerRepository.findByCustomerId(customerId);
		if(customer == null) {
			throw new UsernameNotFoundException("Invalid credentials");
		}
		
		//auto-unlock after 15 minutes
		if(customer.isAccountLocked() && lockExpired(customer)) {
			customer.setAccountLocked(false);
			customer.setFailedAttempts(0);
			customer.setLockTime(null);
			customerRepository.save(customer);
		}
		return new User(customer.getEmail(),
				customer.getPassword(),
				true,               //enabled
				true,               //accountNonExpired
				true,             //credentialsNonExpired
				!customer.isAccountLocked(),
				Collections.emptyList()); //roles
	}
	
	//account lock due to wrong password
	public boolean loginFailed(String customerId) {
		Customer c =customerRepository.findByCustomerId(customerId);
		if(c==null) return false;
		c.setFailedAttempts(c.getFailedAttempts() + 1);
		if(c.getFailedAttempts() >= MAX_ATTEMPTS) {
			c.setAccountLocked(true);
			c.setLockTime(LocalDateTime.now());
		}
		customerRepository.save(c);
		return c.isAccountLocked();
	}
	//login success - counter reset
	public void loginSucceeded(String customerId) {
		Customer c = customerRepository.findByCustomerId(customerId);
		if(c != null && c.getFailedAttempts() > 0 ) {
			c.setFailedAttempts(0);
			customerRepository.save(c);
		}
	}
	
	//manual unlock
	public void unlock(String customerId) {
		Customer c = customerRepository.findByCustomerId(customerId);
		if(c != null) {
			c.setAccountLocked(false);
			c.setFailedAttempts(0);
			c.setLockTime(null);
			customerRepository.save(c);
		}
	}
		
		private boolean lockExpired(Customer c) {
			return c.getLockTime() != null &&
					c.getLockTime().plusMinutes(LOCK_MINUTES).isBefore(LocalDateTime.now());		
	}
}
