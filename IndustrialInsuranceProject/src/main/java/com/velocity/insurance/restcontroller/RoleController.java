package com.velocity.insurance.restcontroller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.velocity.insurance.dto.AssignRoleRequest;
import com.velocity.insurance.entity.Role;
import com.velocity.insurance.entity.User;
import com.velocity.insurance.repository.RoleRepository;
import com.velocity.insurance.service.UserRoleService;

@RestController
@RequestMapping("/api/roles")
public class RoleController {
	@Autowired
	private RoleRepository roleRepository;
	@Autowired
	private UserRoleService userRoleService;
	@PostMapping("/create")
	public ResponseEntity<Role> createRole(@RequestBody Role role) {
		Role savedRole=roleRepository.save(role);
		return ResponseEntity.ok(savedRole);
	}
	@PostMapping("/assign")
	public ResponseEntity<User> assignRole(@RequestBody AssignRoleRequest request) {
		User updatedUser=userRoleService.assignRoleToUser(request);
		return ResponseEntity.ok(updatedUser);
		
		
	}

}
