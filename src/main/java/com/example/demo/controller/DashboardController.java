package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.DashboardDTO;
import com.example.demo.service.IDashboardService;

/**
 * REST Controller for Dashboard API.
 * 
 * This controller provides RESTful endpoints for dashboard and analytics
 * in the enterprise system.
 * 
 * @author Mohan Siva Sai T
 * @version 1.0
 * @since 2024
 */
@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
    
    @Autowired
    private IDashboardService dashboardService;
    
    /**
     * Get user dashboard
     */
    @GetMapping("/user/{userUuid}")
    public ResponseEntity<DashboardDTO> getUserDashboard(@PathVariable String userUuid) {
        DashboardDTO dashboard = dashboardService.getUserDashboard(userUuid);
        return ResponseEntity.ok(dashboard);
    }
    
    /**
     * Get admin dashboard
     */
    @GetMapping("/admin")
    public ResponseEntity<DashboardDTO> getAdminDashboard() {
        DashboardDTO dashboard = dashboardService.getAdminDashboard();
        return ResponseEntity.ok(dashboard);
    }
    
    /**
     * Get project dashboard
     */
    @GetMapping("/project/{projectUuid}")
    public ResponseEntity<DashboardDTO> getProjectDashboard(@PathVariable String projectUuid) {
        DashboardDTO dashboard = dashboardService.getProjectDashboard(projectUuid);
        return ResponseEntity.ok(dashboard);
    }
    
    /**
     * Get team dashboard
     */
    @GetMapping("/team/{teamLeadUuid}")
    public ResponseEntity<DashboardDTO> getTeamDashboard(@PathVariable String teamLeadUuid) {
        DashboardDTO dashboard = dashboardService.getTeamDashboard(teamLeadUuid);
        return ResponseEntity.ok(dashboard);
    }
}
