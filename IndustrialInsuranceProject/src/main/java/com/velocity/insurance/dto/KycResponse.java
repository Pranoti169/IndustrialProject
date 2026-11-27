package com.velocity.insurance.dto;

public class KycResponse {
	 private String status;
	    private String message;

	    public KycResponse(String status, String message) {
	        this.status = status;
	        this.message = message;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public String getMessage() {
	        return message;
	    }
}
