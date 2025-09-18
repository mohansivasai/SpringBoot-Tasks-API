package com.example.demo.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object for Project Member operations.
 * 
 * @author Mohan Siva Sai T
 * @version 1.0
 * @since 2024
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjectMemberDTO {
    
    private Long id;
    private String projectUuid;
    private String projectName;
    private String userUuid;
    private String userName;
    private String userEmail;
    private String role;
    private LocalDateTime joinedAt;
    private Boolean isActive;
}
