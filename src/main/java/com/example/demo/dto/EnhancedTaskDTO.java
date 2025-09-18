package com.example.demo.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Enhanced Data Transfer Object for Task operations.
 * 
 * This DTO is used to transfer comprehensive task data between the client and server
 * for enterprise task management operations with full user and project context.
 * 
 * @author Mohan Siva Sai T
 * @version 1.0
 * @since 2024
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EnhancedTaskDTO {
    
    private String uuid;
    private String taskKey;
    private String title;
    private String description;
    private String status;
    private String priority;
    private String type;
    private String projectUuid;
    private String projectName;
    private String assigneeUuid;
    private String assigneeName;
    private String reporterUuid;
    private String reporterName;
    private Integer storyPoints;
    private Double estimatedHours;
    private Double actualHours;
    private LocalDateTime dueDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime resolvedAt;
    private List<TaskCommentDTO> comments;
    private List<TaskAttachmentDTO> attachments;
}
