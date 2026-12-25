package com.velocity.insurance.dto;

public class RegisterUserResponse {
    private String status;
    private String message;
    private Long userId;

    public RegisterUserResponse() { }
    public RegisterUserResponse(String status, String message, Long userId) {
        this.status = status;
        this.message = message;
        this.userId = userId;
    }
    public String getStatus() { return status; }
    public String getMessage() { return message; }
    public Long getUserId() { return userId; }
}
