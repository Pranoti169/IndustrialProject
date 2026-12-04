package com.velocity.insurance.exception;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse {


	    private String status;
	    private String errorCode;
	    private String message;

	    public ApiResponse() {
	    }

	    public ApiResponse(String status, String errorCode, String message) {
	        this.status = status;
	        this.errorCode = errorCode;
	        this.message = message;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public String getErrorCode() {
	        return errorCode;
	    }

	    public String getMessage() {
	        return message;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }

	    public void setErrorCode(String errorCode) {
	        this.errorCode = errorCode;
	    }

	    public void setMessage(String message) {
	        this.message = message;
	    }
	}

