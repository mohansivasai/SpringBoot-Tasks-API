package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.dto.UserDTO;
import com.example.demo.model.User;

/**
 * Service interface for User management operations.
 * 
 * @author Mohan Siva Sai T
 * @version 1.0
 * @since 2024
 */
public interface IUserService {
    
    /**
     * Create a new user
     */
    UserDTO createUser(UserDTO userDTO);
    
    /**
     * Get user by UUID
     */
    UserDTO getUserByUuid(String uuid);
    
    /**
     * Get user by email
     */
    UserDTO getUserByEmail(String email);
    
    /**
     * Get user by username
     */
    UserDTO getUserByUsername(String username);
    
    /**
     * Get all users
     */
    List<UserDTO> getAllUsers();
    
    /**
     * Get users by role
     */
    List<UserDTO> getUsersByRole(String role);
    
    /**
     * Get users by status
     */
    List<UserDTO> getUsersByStatus(String status);
    
    /**
     * Get users by department
     */
    List<UserDTO> getUsersByDepartment(String department);
    
    /**
     * Get active users
     */
    List<UserDTO> getActiveUsers();
    
    /**
     * Search users by name
     */
    List<UserDTO> searchUsersByName(String name);
    
    /**
     * Update user
     */
    UserDTO updateUser(String uuid, UserDTO userDTO);
    
    /**
     * Update user status
     */
    UserDTO updateUserStatus(String uuid, String status);
    
    /**
     * Update user role
     */
    UserDTO updateUserRole(String uuid, String role);
    
    /**
     * Update last login
     */
    void updateLastLogin(String uuid);
    
    /**
     * Delete user
     */
    void deleteUser(String uuid);
    
    /**
     * Check if user exists by email
     */
    boolean existsByEmail(String email);
    
    /**
     * Check if user exists by username
     */
    boolean existsByUsername(String username);
    
    /**
     * Get user statistics
     */
    UserStatsDTO getUserStats();
    
    /**
     * User statistics DTO
     */
    class UserStatsDTO {
        private long totalUsers;
        private long activeUsers;
        private long newUsersThisMonth;
        private long usersByRole;
        
        // Getters and setters
        public long getTotalUsers() { return totalUsers; }
        public void setTotalUsers(long totalUsers) { this.totalUsers = totalUsers; }
        
        public long getActiveUsers() { return activeUsers; }
        public void setActiveUsers(long activeUsers) { this.activeUsers = activeUsers; }
        
        public long getNewUsersThisMonth() { return newUsersThisMonth; }
        public void setNewUsersThisMonth(long newUsersThisMonth) { this.newUsersThisMonth = newUsersThisMonth; }
        
        public long getUsersByRole() { return usersByRole; }
        public void setUsersByRole(long usersByRole) { this.usersByRole = usersByRole; }
    }
}
