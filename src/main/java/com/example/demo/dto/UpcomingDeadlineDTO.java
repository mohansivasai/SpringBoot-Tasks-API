package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object for Upcoming Deadline.
 * 
 * @author Mohan Siva Sai T
 * @version 1.0
 * @since 2024
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpcomingDeadlineDTO {
    private String taskKey;
    private String title;
    private String projectName;
    private String dueDate;
    private String priority;
}
