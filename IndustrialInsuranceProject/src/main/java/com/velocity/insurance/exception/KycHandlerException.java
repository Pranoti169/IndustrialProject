package com.velocity.insurance.exception;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class KycHandlerException  {
	@ExceptionHandler(KycException.class)
	public ResponseEntity<Map<String, Object>>handleKycException(KycException ex){
		Map<String, Object> body = new LinkedHashMap<>();
		body.put("status", "ERROR");
		body.put("errorCode", ex.getErrorCode());
		body.put("message", ex.getMessage());
		return new ResponseEntity<>(body, ex.getHttpStatus());
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<Map<String, Object>> handleAll(Exception ex){
		Map<String, Object> body = new LinkedHashMap<>();
		body.put("status", "ERROR");
		body.put("errorCode", "SYS_500");
		body.put("message", "Something went wrong");
		return new ResponseEntity<>(body, HttpStatus.INTERNAL_SERVER_ERROR);
	}

}
