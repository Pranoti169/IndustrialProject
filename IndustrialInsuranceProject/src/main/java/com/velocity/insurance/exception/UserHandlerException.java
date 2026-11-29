package com.velocity.insurance.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class UserHandlerException {

	@ExceptionHandler(value = { UserNotFoundException.class })
	public ResponseEntity<Object> handleCustomerNotFoundException(UserNotFoundException userNotFoundException) {
		UserException userException = new UserException(userNotFoundException.getMessage());
		return new ResponseEntity<>(userException, HttpStatus.NOT_FOUND);
	}
}
