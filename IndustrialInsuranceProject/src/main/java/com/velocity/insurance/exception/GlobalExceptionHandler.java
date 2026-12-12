package com.velocity.insurance.exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.velocity.insurance.dto.ApiResponse;
@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiResponse> handleNotFound(ResourceNotFoundException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(new ApiResponse("Error",ex.getMessage()));
	}
		
		@ExceptionHandler(DuplicateResourceException.class)
		public ResponseEntity<ApiResponse> handleDuplicate(DuplicateResourceException ex) {
			return ResponseEntity.status(HttpStatus.CONFLICT)
					.body(new ApiResponse("Error",ex.getMessage()));
		}
		@ExceptionHandler(MethodArgumentNotValidException.class)
		public ResponseEntity<ApiResponse> handleValidation(MethodArgumentNotValidException ex) {
			String msg=ex.getBindingResult().getFieldErrors().stream()
					.findFirst()
					.map(err->err.getDefaultMessage())
					.orElse("Invalid request");
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new ApiResponse("Error",msg));
		}
		@ExceptionHandler(Exception.class)
		public ResponseEntity<ApiResponse> handleGeneric(Exception ex) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse("Error","Something went wrong"));
		}
}

			


