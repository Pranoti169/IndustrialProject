package com.velocity.insurance.exception;

import org.springframework.http.HttpStatus;

/**
 * Thrown by the service layer when login cannot be completed.
 * Carries the business error code (AUTH_xxx) and the HTTP status to return.
 */
public class AuthException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	private final String errorCode;
	private final HttpStatus httpStatus;

	public AuthException(String errorCode, String message, HttpStatus httpStatus) {
		super(message);
		this.errorCode = errorCode;
		this.httpStatus = httpStatus;
	}

	public String getErrorCode() {
		return errorCode;
	}

	public HttpStatus getHttpStatus() {
		return httpStatus;
	}

}
