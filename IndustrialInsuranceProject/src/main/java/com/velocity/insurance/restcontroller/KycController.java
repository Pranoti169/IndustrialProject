package com.velocity.insurance.restcontroller;

import org.springframework.web.bind.annotation.PutMapping;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.velocity.insurance.service.KycService;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.velocity.insurance.service.KycService;
import com.velocity.insurance.dto.KycResponse;

@RestController
@RequestMapping("/api/v1/users/kyc")
public class KycController {
	private final KycService kycService;

    public KycController(KycService kycService) {
        this.kycService = kycService;
    }

    @PutMapping("/status")
    public KycResponse updateKycStatus(@RequestBody KycRequest request) {
    	 
    	kycService.updateKycStatus(
                 request.getUserId(),
                 request.getStatus()
         );

         return new KycResponse(
                 "SUCCESS",
                 "KYC status updated successfully"
         );
     }

        
    

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleInvalidStatus(IllegalArgumentException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ex.getMessage());
    }

}
