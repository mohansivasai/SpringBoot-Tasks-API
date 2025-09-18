package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object for Project Statistics.
 * 
 * @author Mohan Siva Sai T
 * @version 1.0
 * @since 2024
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjectStatsDTO {
    private Long totalProjects;
    private Long activeProjects;
    private Long completedProjects;
    private Long overdueProjects;
}
