package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object for Task Statistics.
 * 
 * @author Mohan Siva Sai T
 * @version 1.0
 * @since 2024
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskStatsDTO {
    private Long totalTasks;
    private Long myTasks;
    private Long completedTasks;
    private Long overdueTasks;
    private Long tasksThisWeek;
    private Double averageCompletionTime;
}
