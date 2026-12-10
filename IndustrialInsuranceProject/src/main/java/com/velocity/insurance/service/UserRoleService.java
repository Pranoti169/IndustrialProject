package com.velocity.insurance.service;
import com.velocity.insurance.dto.AssignRoleRequest;
import com.velocity.insurance.entity.User;
public interface UserRoleService {
	User assignRoleToUser(AssignRoleRequest request);

}
