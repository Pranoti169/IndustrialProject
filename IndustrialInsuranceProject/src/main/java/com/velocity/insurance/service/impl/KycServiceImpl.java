 package com.velocity.insurance.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.velocity.insurance.entity.Kyc;
import com.velocity.insurance.entity.KycDetails;
import com.velocity.insurance.exception.KycException;
import com.velocity.insurance.repository.KycRepository;
import com.velocity.insurance.repository.KycDetailsRepository;
import com.velocity.insurance.repository.UserRepository;
import com.velocity.insurance.service.KycService;

@Service
public class KycServiceImpl implements KycService {

    @Autowired
    private KycRepository kycRepository;

    @Autowired
    private KycDetailsRepository kycDetailsRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public String updateKycStatus(Integer userId, String status) {

        if (!"VERIFIED".equals(status) && !"REJECTED".equals(status)) {
            throw new IllegalArgumentException("Invalid KYC status");
        }

        Kyc kyc = kycRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("KYC not found"));

        kyc.setStatus(status);
        kycRepository.save(kyc);

        return "KYC status updated successfully";
    }

    @Override
    public KycDetails submitKyc(KycDetails kyc) {

        if (kyc.getUserId() == null) {
            throw new KycException("KYC_001", "UserId is required", HttpStatus.BAD_REQUEST);
        }

        if (!userRepository.existsById(kyc.getUserId())) {
            throw new KycException("USER_001", "User not found", HttpStatus.NOT_FOUND);
        }

        if (kycDetailsRepository.existsByUserId(kyc.getUserId())) {
            throw new KycException("USER_002", "KYC already submitted", HttpStatus.CONFLICT);
        }

        kyc.setId(null);
        return kycDetailsRepository.save(kyc);
    }
}  
