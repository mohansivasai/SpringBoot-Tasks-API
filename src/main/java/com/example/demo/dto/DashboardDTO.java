package com.example.demo.dto;

import java.util.List;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object for Dashboard operations.
 * 
 * This DTO provides comprehensive dashboard data for users
 * including task statistics, project overview, and team performance.
 * 
 * @author Mohan Siva Sai T
 * @version 1.0
 * @since 2024
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardDTO {
    
    private UserStatsDTO userStats;
    private ProjectStatsDTO projectStats;
    private TaskStatsDTO taskStats;
    private List<RecentActivityDTO> recentActivities;
    private List<UpcomingDeadlineDTO> upcomingDeadlines;
    private Map<String, Integer> taskStatusDistribution;
    private Map<String, Integer> priorityDistribution;
    private List<TeamMemberDTO> teamMembers;
}
