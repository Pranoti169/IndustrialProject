package com.velocity.insurance.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Common response wrapper.
 *
 * Success : { "status": "SUCCESS", "data": {...} }  or  { "status": "SUCCESS", "message": "..." }
 * Failure : { "status": "ERROR", "errorCode": "AUTH_003", "message": "Invalid credentials" }
 *
 * Fields that are null are left out of the JSON.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

	private String status;
	private T data;
	private String errorCode;
	private String message;

	private ApiResponse(String status, T data, String errorCode, String message) {
		this.status = status;
		this.data = data;
		this.errorCode = errorCode;
		this.message = message;
	}

	public static <T> ApiResponse<T> success(T data) {
		return new ApiResponse<>("SUCCESS", data, null, null);
	}

	public static ApiResponse<Void> successMessage(String message) {
		return new ApiResponse<>("SUCCESS", null, null, message);
	}

	public static ApiResponse<Void> error(String errorCode, String message) {
		return new ApiResponse<>("ERROR", null, errorCode, message);
	}

	public String getStatus() {
		return status;
	}

	public T getData() {
		return data;
	}

	public String getErrorCode() {
		return errorCode;
	}

	public String getMessage() {
		return message;
	}

}
