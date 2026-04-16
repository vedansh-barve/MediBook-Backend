package com.medibook.dto.dtoRequest;

import lombok.Data;

@Data
public class RegisterRequest {
	
	private String fullName;
    private String email;
    private String password;
    private String phone;
    private String role;
    private String provider;
    private boolean isActive;
    
}
