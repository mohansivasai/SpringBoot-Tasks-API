package com.example.demo.service;

import com.example.demo.dto.DashboardDTO;

/**
 * Service interface for Dashboard operations.
 * 
 * @author Mohan Siva Sai T
 * @version 1.0
 * @since 2024
 */
public interface IDashboardService {
    
    /**
     * Get user dashboard
     */
    DashboardDTO getUserDashboard(String userUuid);
    
    /**
     * Get admin dashboard
     */
    DashboardDTO getAdminDashboard();
    
    /**
     * Get project dashboard
     */
    DashboardDTO getProjectDashboard(String projectUuid);
    
    /**
     * Get team dashboard
     */
    DashboardDTO getTeamDashboard(String teamLeadUuid);
}
