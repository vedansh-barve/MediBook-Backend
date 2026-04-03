package com.medibook.service;

import com.medibook.dto.dtoRequest.LoginRequest;
import com.medibook.dto.dtoRequest.RegisterRequest;
import com.medibook.dto.dtoResponse.AuthResponse;
import com.medibook.entity.User;

public interface AuthService {

	User register(RegisterRequest request);
	
	AuthResponse login(LoginRequest request);
	
	void logout(String token);
//	
//	boolean validateToken(String token);
//	
//	String refreshToken(String token);
//	
	User getUserByEmail(String email);
//	
	User getUserById(int userId);
//	
	User updateProfile(int userId, User user);
//	
	void changePassword(int userId, String newPassword);
//	
	void deactivateAccount(int userId);
}
