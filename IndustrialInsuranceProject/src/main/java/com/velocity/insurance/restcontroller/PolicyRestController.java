package com.velocity.insurance.restcontroller;

import com.velocity.insurance.dto.ApiResponse;
import com.velocity.insurance.dto.PolicyDetailResponse;
import com.velocity.insurance.dto.PolicyRequest;
import com.velocity.insurance.dto.PolicyTypeRequest;
import com.velocity.insurance.service.PolicyService;
import com.velocity.insurance.util.MessageUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/policies")
public class PolicyRestController {

	@Autowired
	private PolicyService policyService;

	@GetMapping("/getMessage")
	public String getMessage() {
		return MessageUtil.upperCaseMessage("Hello, " + "\n" + "01st August 2026 Java Full Stack Development Batch");
	}
	
	@PostMapping("/types")
	public ResponseEntity<ApiResponse> createPolicyType(
			@Valid @RequestBody PolicyTypeRequest request) {

		policyService.createPolicyType(request);

		ApiResponse response = new ApiResponse(
				"SUCCESS",
				"Policy type created successfully"
		);

		return new ResponseEntity<>(
				response,
				HttpStatus.CREATED
		);
	}
	
    @PostMapping("/createPolicy")
    public ResponseEntity<ApiResponse> createPolicy(
            @Valid @RequestBody PolicyRequest request) {

        policyService.createPolicy(request);

        ApiResponse response = new ApiResponse(
                "SUCCESS",
                "Policy created successfully"
        );

        return new ResponseEntity<>(
                response,
                HttpStatus.CREATED
        );
    }

    @GetMapping("/getPolicyById/{id}")
    public ResponseEntity<PolicyDetailResponse> getPolicyById(@PathVariable Long id) {
        PolicyDetailResponse response = policyService.getPolicyById(id);
        return ResponseEntity.ok(response);
    }
}