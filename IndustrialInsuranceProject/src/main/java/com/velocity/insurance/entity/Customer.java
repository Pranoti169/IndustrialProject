package com.velocity.insurance.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Customer {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(unique = true, nullable = false)
	private String customerId;
	
	private String name;
	private String email;
	private String password;
	private Long mobileNumber;
	
	private int failedAttempts = 0;
	private boolean accountLocked = false;
	private LocalDateTime lockTime;
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public Long getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(Long mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public int getFailedAttempts() {
		return failedAttempts;
	}
	public void setFailedAttempts(int failedAttempts) {
		this.failedAttempts = failedAttempts;
	}
	public boolean isAccountLocked() {
		return accountLocked;
	}
	public void setAccountLocked(boolean accountLocked) {
		this.accountLocked = accountLocked;
	}
	public LocalDateTime getLockTime() {
		return lockTime;
	}
	public void setLockTime(LocalDateTime lockTime) {
		this.lockTime = lockTime;
	}
	@Override
	public String toString() {
		return "Customer [id=" + id + ", customerId=" + customerId + ", name=" + name + ", email=" + email
				+ ", password=" + password + ", mobileNumber=" + mobileNumber + ", failedAttempts=" + failedAttempts
				+ ", accountLocked=" + accountLocked + ", lockTime=" + lockTime + "]";
	}
	
}

