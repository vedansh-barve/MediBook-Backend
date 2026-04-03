package com.medibook.service;

import org.springframework.stereotype.Service;

import org.springframework.security.core.userdetails.UserDetails;

import com.medibook.entity.User;
import com.medibook.repository.UserRepository;

@Service
public class CustomUserDetailsService {

private UserRepository repository;
	
	public CustomUserDetailsService(UserRepository repository) {
		this.repository = repository;
	}
	
	public UserDetails loadUserByEmail(String email) {
		 User user = repository.findByEmail(email)
	                .orElseThrow(() -> new RuntimeException("User not found"));

	        return org.springframework.security.core.userdetails.User
	                .builder()
	                .username(user.getEmail())
	                .password(user.getPassword())
	                .roles(user.getRole())
	                .build();
	}
}
