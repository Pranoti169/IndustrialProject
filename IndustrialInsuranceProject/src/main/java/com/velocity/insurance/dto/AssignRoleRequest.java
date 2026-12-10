package com.velocity.insurance.dto;

public class AssignRoleRequest {
	private Integer userId;
	private String roleName;
	public Integer getUserId() {
		return userId;
		
	}
	public String getRoleName() {
		return roleName;
	}
	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}
	public void setUserId(Integer userId) {
		this.userId = userId;
	}
}
	