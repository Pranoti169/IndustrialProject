package com.velocity.insurance.exception;

import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.velocity.insurance.dto.ApiResponse;
import com.velocity.insurance.restcontroller.AuthRestController;

/**
 * Converts exceptions thrown inside AuthRestController into the standard
 * { "status": "ERROR", "errorCode": "...", "message": "..." } JSON.
 *
 * AUTH_001 - request validation failed / body unreadable
 * AUTH_002 - user is not ACTIVE
 * AUTH_003 - invalid credentials
 * AUTH_500 - unexpected server error
 */
@RestControllerAdvice(assignableTypes = AuthRestController.class)
public class AuthHandlerException {

	@ExceptionHandler(AuthException.class)
	public ResponseEntity<ApiResponse<Void>> handleAuthException(AuthException ex) {
		return ResponseEntity.status(ex.getHttpStatus()).body(ApiResponse.error(ex.getErrorCode(), ex.getMessage()));
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiResponse<Void>> handleValidation(MethodArgumentNotValidException ex) {
		String message = ex.getBindingResult().getFieldErrors().stream().map(error -> error.getDefaultMessage())
				.sorted().collect(Collectors.joining("; "));
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.error("AUTH_001", message));
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ApiResponse<Void>> handleUnreadableBody(HttpMessageNotReadableException ex) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(ApiResponse.error("AUTH_001", "Request body is missing or not valid JSON"));
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiResponse<Void>> handleOthers(Exception ex) {
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body(ApiResponse.error("AUTH_500", "Something went wrong. Please try again later"));
	}

}
