package com.velocity.insurance.service.impl;

import com.velocity.insurance.dto.PolicyRequest;
import com.velocity.insurance.dto.PolicyTypeRequest;
import com.velocity.insurance.entity.Policy;
import com.velocity.insurance.entity.PolicyType;
import com.velocity.insurance.repository.PolicyRepository;
import com.velocity.insurance.repository.PolicyTypeRepository;
import com.velocity.insurance.service.PolicyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class PolicyServiceImpl implements PolicyService {

    @Autowired
    private PolicyTypeRepository policyTypeRepository;

    @Autowired
    private PolicyRepository policyRepository;

    @Override
    public void createPolicyType(PolicyTypeRequest request) {

        // Check duplicate policy type
        if (policyTypeRepository.existsByNameIgnoreCase(
                request.getName().trim())) {

            throw new RuntimeException(
                    "Policy type already exists");
        }

        PolicyType policyType = new PolicyType();

        policyType.setName(request.getName().trim());
        policyType.setDescription(request.getDescription());
        policyType.setBasePremium(request.getBasePremium());

        policyTypeRepository.save(policyType);
    }


	@Override
    public void createPolicy(PolicyRequest request) {

        // Check whether policy type exists
        PolicyType policyType = policyTypeRepository
                .findById(request.getPolicyTypeId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Policy type not found"
                ));

        // Create Policy object
        Policy policy = new Policy();

        policy.setPolicyType(policyType);

        policy.setPolicyName(request.getPolicyName());

        policy.setCoverageAmount(request.getCoverageAmount());

        policy.setDurationInYears(request.getDurationInYears());

        // Save policy
        policyRepository.save(policy);
    }
}
