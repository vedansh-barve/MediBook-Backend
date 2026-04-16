package com.medibook.service;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.medibook.dto.dtoResponse.AuthResponse;
import com.medibook.dto.dtoRequest.LoginRequest;
import com.medibook.dto.dtoRequest.RegisterRequest;
import com.medibook.entity.User;
import com.medibook.exception.ResourceNotFoundException;
import com.medibook.repository.UserRepository;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    // register
    @Override
    public User register(RegisterRequest request) {

        Optional<User> existingUser = userRepository.findByEmail(request.getEmail());

        if (existingUser.isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());

        // Encrypt password
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setPhone(request.getPhone());
        user.setRole(request.getRole());
        user.setProvider(request.getProvider());
        user.setIsActive(true);

        return userRepository.save(user);
        
    }

    // LOGIN + JWT
    @Override
    public AuthResponse login(LoginRequest request) {

    	User user = userRepository.findByEmail(request.getEmail()).orElseThrow(()-> new RuntimeException("User not found!"));
		
		if(!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
			throw new RuntimeException("Invalid Password!");
		}
		String token = jwtService.generateToken(request.getEmail());
		return new AuthResponse(token,"Login Successfully", user.getRole());
    }
    
    @Override
    public User updateProfile(int userId, User user) {
    	User existingUser = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
    	
    	existingUser.setFullName(user.getFullName());
        existingUser.setPhone(user.getPhone());
        existingUser.setProfilePicUrl(user.getProfilePicUrl());
        
        return userRepository.save(existingUser);
    }
    
    @Override
    public User getUserById(int userId) {
    	User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not Found"));
    	return user;
    }
    
    @Override
    public User getUserByEmail(String email) {
    	User user = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found"));
    	return user;
    }
    
    @Override
    public void changePassword(int userId, String newPassword) {
    	User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
    	user.setPassword(passwordEncoder.encode(newPassword));
    	userRepository.save(user);
    	return;
    }
    
    @Override
    public void deactivateAccount(int userId) {
    	User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
    	user.setIsActive(false);
    	userRepository.save(user);
    	return;
    }
    
    @Override
    public void logout(String token) {
    	if (token != null && token.startsWith("Bearer ")) {
            String jwt = token.substring(7);
            jwtService.invalidateToken(jwt);
        }
    }
}