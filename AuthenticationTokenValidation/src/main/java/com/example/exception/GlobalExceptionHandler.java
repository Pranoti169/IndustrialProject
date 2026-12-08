package com.example.exception;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<Map<String, Object>> handleRuntimeException(
	        RuntimeException ex) {

	    ex.printStackTrace();

	    System.out.println("ERROR MESSAGE: " + ex.getMessage());

	    if ("AUTH_007".equals(ex.getMessage())) {

	        Map<String, Object> response = new LinkedHashMap<>();

	        response.put("status", "ERROR");
	        response.put("errorCode", "AUTH_007");
	        response.put("message", "Invalid or expired token");

	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
	                .body(response);
	    }

	    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	            .body(Map.of(
	                    "status", "ERROR",
	                    "errorCode", "SYS_500",
	                    "message", "Something went wrong"
	            ));
	}
}