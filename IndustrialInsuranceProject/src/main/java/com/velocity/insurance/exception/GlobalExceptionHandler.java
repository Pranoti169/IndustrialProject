
package com.velocity.insurance.exception;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Handle Response Status Exception
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, Object>> handleResponseStatusException(
            ResponseStatusException ex) {

        Map<String, Object> response = new LinkedHashMap<>();

        if (ex.getStatusCode() == HttpStatus.CONFLICT) {
            response.put("status", "ERROR");
            response.put("errorCode", "USER_001");
            response.put("message", "User profile already exists");

            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(response);
        }

        response.put("status", "ERROR");
        response.put("errorCode", "SYS_500");
        response.put("message", ex.getReason());

        return ResponseEntity
                .status(ex.getStatusCode())
                .body(response);
    }

    // Handle KYC Exception
    @ExceptionHandler(KycException.class)
    public ResponseEntity<Map<String, Object>> handleKycException(
            KycException ex) {

        Map<String, Object> response = new LinkedHashMap<>();

        response.put("status", "ERROR");
        response.put("errorCode", ex.getErrorCode());
        response.put("message", ex.getMessage());

        return new ResponseEntity<>(
                response,
                ex.getHttpStatus()
        );
    }

    // Handle Runtime Exception
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleException(
            RuntimeException ex) {

        Map<String, String> response = new LinkedHashMap<>();

        response.put("status", "ERROR");
        response.put("message", ex.getMessage());

        return new ResponseEntity<>(
                response,
                HttpStatus.NOT_FOUND
        );
    }
}
