package com.velocity.insurance.service.impl;

import com.velocity.insurance.dto.PolicyTypeRequest;
import com.velocity.insurance.entity.PolicyType;
import com.velocity.insurance.repository.PolicyTypeRepository;
import com.velocity.insurance.service.PolicyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PolicyServiceImpl implements PolicyService {

    @Autowired
    private PolicyTypeRepository policyTypeRepository;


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
}
