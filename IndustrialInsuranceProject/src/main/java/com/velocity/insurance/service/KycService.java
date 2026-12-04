package com.velocity.insurance.service;

import com.velocity.insurance.entity.KycDetails;

public interface KycService {

    String updateKycStatus(Integer userId, String status);

    KycDetails submitKyc(KycDetails kyc);

}