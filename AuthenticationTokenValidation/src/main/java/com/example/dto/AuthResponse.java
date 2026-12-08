package com.example.dto;

//import javax.xml.crypto.Data;

public class AuthResponse {

	private String status;
	private Data data;
	
	public AuthResponse(String status, Data data) {
		this.status = status;
		this.data = data;
	}
	public static class Data{
		
		private boolean isValid;
		private Long userId;
		
		public Data(boolean isValid, Long userId) {
			this.isValid = isValid;
			this.userId = userId;
		}
		public boolean isValid() {
			return isValid;
		}
		public Long getUserId() {
			return userId;
		}
	}
	public String getStatus() {
		return status;
	}
	public Data getData() {
		return data;
	}
}
