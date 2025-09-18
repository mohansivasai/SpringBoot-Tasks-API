package com.example.demo.service.impl;

import java.time.LocalDateTime;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.AuthRequestDTO;
import com.example.demo.dto.AuthResponseDTO;
import com.example.demo.dto.UserDTO;
import com.example.demo.model.User;
import com.example.demo.repository.IUserRepository;
import com.example.demo.service.IAuthService;
import com.example.demo.service.IUserService;

/**
 * Service implementation for Authentication operations.
 * 
 * @author Mohan Siva Sai T
 * @version 1.0
 * @since 2024
 */
@Service
@Transactional
public class AuthServiceImpl implements IAuthService {
    
    @Autowired
    private IUserRepository userRepository;
    
    @Autowired
    private IUserService userService;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    // JWT secret and expiration (should be in properties)
    private static final String JWT_SECRET = "mySecretKey";
    private static final long JWT_EXPIRATION = 86400000; // 24 hours
    
    @Override
    public AuthResponseDTO login(AuthRequestDTO authRequest) {
        // Find user by username or email
        User user = userRepository.findByUsername(authRequest.getUsername())
            .orElse(userRepository.findByEmail(authRequest.getUsername())
                .orElseThrow(() -> new RuntimeException("Invalid credentials")));
        
        // Check password
        if (!passwordEncoder.matches(authRequest.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        
        // Check if user is active
        if (user.getStatus() != User.UserStatus.ACTIVE) {
            throw new RuntimeException("User account is not active");
        }
        
        // Update last login
        user.setLastLogin(LocalDateTime.now());
        userRepository.save(user);
        
        // Generate JWT tokens (simplified - in real implementation, use JWT library)
        String accessToken = generateAccessToken(user);
        String refreshToken = generateRefreshToken(user);
        
        // Convert user to DTO
        UserDTO userDTO = convertToUserDTO(user);
        
        // Create response
        AuthResponseDTO response = new AuthResponseDTO();
        response.setAccessToken(accessToken);
        response.setRefreshToken(refreshToken);
        response.setTokenType("Bearer");
        response.setExpiresIn(JWT_EXPIRATION);
        response.setUser(userDTO);
        
        return response;
    }
    
    @Override
    public UserDTO register(UserDTO userDTO) {
        // Check if user already exists
        if (userRepository.existsByEmail(userDTO.getEmail())) {
            throw new RuntimeException("User with email " + userDTO.getEmail() + " already exists");
        }
        
        if (userRepository.existsByUsername(userDTO.getUsername())) {
            throw new RuntimeException("User with username " + userDTO.getUsername() + " already exists");
        }
        
        // Create new user
        User user = new User();
        user.setEmail(userDTO.getEmail());
        user.setUsername(userDTO.getUsername());
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        user.setFirstName(userDTO.getFirstName());
        user.setLastName(userDTO.getLastName());
        user.setPhoneNumber(userDTO.getPhoneNumber());
        user.setDepartment(userDTO.getDepartment());
        user.setRole(User.UserRole.valueOf(userDTO.getRole()));
        user.setStatus(User.UserStatus.PENDING_ACTIVATION); // Require activation
        
        User savedUser = userRepository.save(user);
        return convertToUserDTO(savedUser);
    }
    
    @Override
    public AuthResponseDTO refreshToken(String refreshToken) {
        // In a real implementation, validate the refresh token
        // For now, we'll just return a new token
        // This should validate the refresh token and generate new access token
        
        // Extract user from refresh token (simplified)
        String userUuid = extractUserUuidFromToken(refreshToken);
        User user = userRepository.findByUuid(userUuid)
            .orElseThrow(() -> new RuntimeException("Invalid refresh token"));
        
        // Generate new tokens
        String newAccessToken = generateAccessToken(user);
        String newRefreshToken = generateRefreshToken(user);
        
        // Convert user to DTO
        UserDTO userDTO = convertToUserDTO(user);
        
        // Create response
        AuthResponseDTO response = new AuthResponseDTO();
        response.setAccessToken(newAccessToken);
        response.setRefreshToken(newRefreshToken);
        response.setTokenType("Bearer");
        response.setExpiresIn(JWT_EXPIRATION);
        response.setUser(userDTO);
        
        return response;
    }
    
    @Override
    public void logout(String token) {
        // In a real implementation, add token to blacklist
        // For now, we'll just log the logout
        System.out.println("User logged out with token: " + token);
    }
    
    @Override
    public void forgotPassword(String email) {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
        
        // In a real implementation, generate reset token and send email
        // For now, we'll just log the request
        System.out.println("Password reset requested for email: " + email);
    }
    
    @Override
    public void resetPassword(String token, String newPassword) {
        // In a real implementation, validate reset token
        // For now, we'll just log the request
        System.out.println("Password reset with token: " + token);
        
        // Extract user from token (simplified)
        String userUuid = extractUserUuidFromToken(token);
        User user = userRepository.findByUuid(userUuid)
            .orElseThrow(() -> new RuntimeException("Invalid reset token"));
        
        // Update password
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }
    
    @Override
    @Transactional(readOnly = true)
    public boolean validateToken(String token) {
        try {
            // In a real implementation, validate JWT token
            // For now, we'll just check if it's not null
            return token != null && !token.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }
    
    @Override
    @Transactional(readOnly = true)
    public UserDTO getUserFromToken(String token) {
        try {
            // In a real implementation, extract user from JWT token
            // For now, we'll just return a default user
            String userUuid = extractUserUuidFromToken(token);
            User user = userRepository.findByUuid(userUuid)
                .orElseThrow(() -> new RuntimeException("Invalid token"));
            
            return convertToUserDTO(user);
        } catch (Exception e) {
            throw new RuntimeException("Invalid token");
        }
    }
    
    // Helper methods
    private String generateAccessToken(User user) {
        // In a real implementation, use JWT library to generate token
        // For now, we'll return a simple token
        return "access_token_" + user.getUuid() + "_" + System.currentTimeMillis();
    }
    
    private String generateRefreshToken(User user) {
        // In a real implementation, use JWT library to generate refresh token
        // For now, we'll return a simple token
        return "refresh_token_" + user.getUuid() + "_" + System.currentTimeMillis();
    }
    
    private String extractUserUuidFromToken(String token) {
        // In a real implementation, decode JWT token to extract user UUID
        // For now, we'll extract from our simple token format
        if (token.startsWith("access_token_") || token.startsWith("refresh_token_")) {
            String[] parts = token.split("_");
            if (parts.length >= 3) {
                return parts[2];
            }
        }
        throw new RuntimeException("Invalid token format");
    }
    
    private UserDTO convertToUserDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setUuid(user.getUuid());
        dto.setEmail(user.getEmail());
        dto.setUsername(user.getUsername());
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setPhoneNumber(user.getPhoneNumber());
        dto.setDepartment(user.getDepartment());
        dto.setRole(user.getRole().name());
        dto.setStatus(user.getStatus().name());
        dto.setLastLogin(user.getLastLogin());
        dto.setCreatedAt(user.getCreatedAt());
        dto.setUpdatedAt(user.getUpdatedAt());
        return dto;
    }
}
