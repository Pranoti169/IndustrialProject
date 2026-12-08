package com.example.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.response.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

	    @ExceptionHandler(RuntimeException.class)
	    public ResponseEntity<ApiResponse> handleRuntimeException(
	            RuntimeException ex) {

	        ApiResponse response = new ApiResponse(
	                "FAILED",
	                ex.getMessage()
	        );

	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                .body(response);
	    }

	    @ExceptionHandler(MethodArgumentNotValidException.class)
	    public ResponseEntity<ApiResponse> handleValidationException(
	            MethodArgumentNotValidException ex) {

	        String message = ex.getBindingResult()
	                .getFieldErrors()
	                .get(0)
	                .getDefaultMessage();

	        ApiResponse response = new ApiResponse(
	                "FAILED",
	                message
	        );

	        return ResponseEntity.badRequest().body(response);
	    }

}
