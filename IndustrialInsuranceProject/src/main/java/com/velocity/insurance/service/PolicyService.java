package com.velocity.insurance.service;

import com.velocity.insurance.dto.PolicyDetailResponse;
import com.velocity.insurance.dto.PolicyRequest;
import com.velocity.insurance.dto.PolicyTypeRequest;

public interface PolicyService {

    public void createPolicyType(PolicyTypeRequest request);
    public void createPolicy(PolicyRequest request);
    public PolicyDetailResponse getPolicyById(Long id);

}