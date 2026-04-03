package com.medibook.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.medibook.dto.dtoRequest.LoginRequest;
import com.medibook.dto.dtoRequest.PasswordChangeRequest;
import com.medibook.dto.dtoRequest.RegisterRequest;
import com.medibook.dto.dtoResponse.AuthResponse;
import com.medibook.entity.User;
import com.medibook.service.AuthService;

@RestController
@RequestMapping("/auth")
public class UserController {

	private final AuthService authService;
	
	// constructor Injection
	public UserController(AuthService authService) {
		this.authService = authService;
	}
	
	@PostMapping("/register")
	public ResponseEntity<User> register(@RequestBody RegisterRequest request){
		return ResponseEntity.ok(authService.register(request));
	}
	
	@PostMapping("/login")
	public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request){
		return ResponseEntity.ok(authService.login(request));
	}
	
	@PutMapping("/profile/{id}")
	public ResponseEntity<User> updateProfile(@PathVariable int id, @RequestBody User user){
		User updatedUser = authService.updateProfile(id, user);
		return ResponseEntity.ok(updatedUser);
	}
	
	@GetMapping("/profile/search-id")
	public ResponseEntity<User> getUserById(@RequestParam int id){
		User user = authService.getUserById(id);
		return ResponseEntity.ok(user);
	}
	
	@GetMapping("/profile/search-email")
	public ResponseEntity<User> getUserByEmail(@RequestParam String email){
		User user = authService.getUserByEmail(email);
		return ResponseEntity.ok(user);
	}
	
	@PatchMapping("/profile/change-password")
	public ResponseEntity<String> changePassword(@RequestBody PasswordChangeRequest request){
		 authService.changePassword(request.getId(), request.getPassword());
		 return ResponseEntity.ok("Password Changed Successfully");
	}
	
	@PatchMapping("/profile/deactivate")
	public ResponseEntity<String> deactivateAccount(@RequestParam int id){
		authService.deactivateAccount(id);
		return ResponseEntity.ok("Account Deactivate Successfully");
	}
	
	@PostMapping("/logout")
	public ResponseEntity<String> logout(@RequestHeader("Authorization") String token){
		authService.logout(token);
		return ResponseEntity.ok("Logout Successfully");
	}
}
