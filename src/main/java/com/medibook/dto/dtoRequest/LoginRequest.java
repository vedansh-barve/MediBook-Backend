package com.medibook.dto.dtoRequest;

import lombok.Data;

@Data
public class LoginRequest {
	private String email;
    private String password;
}
