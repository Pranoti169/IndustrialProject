package com.velocity.insurance.service.impl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.velocity.insurance.dto.AssignRoleRequest;
import com.velocity.insurance.entity.Role;
import com.velocity.insurance.entity.User;
import com.velocity.insurance.repository.RoleRepository;
import com.velocity.insurance.repository.UserRepository;
import com.velocity.insurance.service.UserRoleService;
@Service
public class UserRoleServiceImpl implements UserRoleService {
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private RoleRepository roleRepository;
	@Override
	public User assignRoleToUser(AssignRoleRequest request) {
		User user=userRepository.findById(request.getUserId())
				.orElseThrow(()->new RuntimeException("User Not Found With Id:"+request.getUserId()));
		Role role=roleRepository.findByRolename(request.getRoleName())
				.orElseThrow(()->new RuntimeException("Role Not Found:"+request.getRoleName()));
		boolean alreadyHasRole=user.getRoles().stream()
				.anyMatch(r->r.getRolename().equalsIgnoreCase(role.getRolename()));
		if(alreadyHasRole) {
			throw new RuntimeException("Role already assigned to user");
		}
		user.getRoles().add(role);
		return userRepository.save(user);
		
		
	}

}
