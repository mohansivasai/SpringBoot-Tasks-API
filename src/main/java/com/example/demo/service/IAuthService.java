package com.example.demo.service;

import com.example.demo.dto.AuthRequestDTO;
import com.example.demo.dto.AuthResponseDTO;
import com.example.demo.dto.UserDTO;

/**
 * Service interface for Authentication operations.
 * 
 * @author Mohan Siva Sai T
 * @version 1.0
 * @since 2024
 */
public interface IAuthService {
    
    /**
     * User login
     */
    AuthResponseDTO login(AuthRequestDTO authRequest);
    
    /**
     * User registration
     */
    UserDTO register(UserDTO userDTO);
    
    /**
     * Refresh JWT token
     */
    AuthResponseDTO refreshToken(String refreshToken);
    
    /**
     * User logout
     */
    void logout(String token);
    
    /**
     * Forgot password
     */
    void forgotPassword(String email);
    
    /**
     * Reset password
     */
    void resetPassword(String token, String newPassword);
    
    /**
     * Validate token
     */
    boolean validateToken(String token);
    
    /**
     * Get user from token
     */
    UserDTO getUserFromToken(String token);
}
