package com.velocity.insurance.service.impl;

import org.springframework.stereotype.Service;

import com.velocity.insurance.repository.KycRepository;
import com.velocity.insurance.service.KycService;
import com.velocity.insurance.entity.Kyc;
@Service
public class KycServiceImpl  implements KycService {
	
private final KycRepository kycRepository;
public KycServiceImpl(KycRepository kycRepository) {
    this.kycRepository = kycRepository;
}
	

@Override
public String updateKycStatus(Integer userId, String status) {
	if (!status.equals("VERIFIED") && !status.equals("REJECTED")) {
	    throw new IllegalArgumentException("Invalid KYC status");
	}
	 Kyc kyc = kycRepository.findById(userId)
	            .orElseThrow(() -> new RuntimeException("KYC not found"));

	    kyc.setStatus(status);

	    kycRepository.save(kyc);

	    return "KYC status updated successfully";
	}
}


