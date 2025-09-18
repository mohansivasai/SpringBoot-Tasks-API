package com.example.demo.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object for Project operations.
 * 
 * This DTO is used to transfer project data between the client and server
 * for project management operations in the enterprise task management system.
 * 
 * @author Mohan Siva Sai T
 * @version 1.0
 * @since 2024
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjectDTO {
    
    private String uuid;
    private String name;
    private String description;
    private String projectKey;
    private String status;
    private String priority;
    private String createdByUuid;
    private String createdByName;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Integer taskCount;
    private Integer memberCount;
}
