package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.ProjectDTO;
import com.example.demo.dto.ProjectMemberDTO;

/**
 * Service interface for Project management operations.
 * 
 * @author Mohan Siva Sai T
 * @version 1.0
 * @since 2024
 */
public interface IProjectService {
    
    /**
     * Create a new project
     */
    ProjectDTO createProject(ProjectDTO projectDTO, String creatorUuid);
    
    /**
     * Get project by UUID
     */
    ProjectDTO getProjectByUuid(String uuid);
    
    /**
     * Get project by project key
     */
    ProjectDTO getProjectByKey(String projectKey);
    
    /**
     * Get all projects
     */
    List<ProjectDTO> getAllProjects();
    
    /**
     * Get projects by creator
     */
    List<ProjectDTO> getProjectsByCreator(String creatorUuid);
    
    /**
     * Get projects by member
     */
    List<ProjectDTO> getProjectsByMember(String memberUuid);
    
    /**
     * Get projects by status
     */
    List<ProjectDTO> getProjectsByStatus(String status);
    
    /**
     * Get projects by priority
     */
    List<ProjectDTO> getProjectsByPriority(String priority);
    
    /**
     * Get active projects
     */
    List<ProjectDTO> getActiveProjects();
    
    /**
     * Search projects by name
     */
    List<ProjectDTO> searchProjectsByName(String name);
    
    /**
     * Update project
     */
    ProjectDTO updateProject(String uuid, ProjectDTO projectDTO);
    
    /**
     * Update project status
     */
    ProjectDTO updateProjectStatus(String uuid, String status);
    
    /**
     * Update project priority
     */
    ProjectDTO updateProjectPriority(String uuid, String priority);
    
    /**
     * Delete project
     */
    void deleteProject(String uuid);
    
    /**
     * Add team member to project
     */
    ProjectMemberDTO addTeamMember(String projectUuid, String userUuid, String role);
    
    /**
     * Remove team member from project
     */
    void removeTeamMember(String projectUuid, String userUuid);
    
    /**
     * Update team member role
     */
    ProjectMemberDTO updateTeamMemberRole(String projectUuid, String userUuid, String role);
    
    /**
     * Get project members
     */
    List<ProjectMemberDTO> getProjectMembers(String projectUuid);
    
    /**
     * Check if user is project member
     */
    boolean isUserProjectMember(String projectUuid, String userUuid);
    
    /**
     * Get project statistics
     */
    ProjectStatsDTO getProjectStats();
    
    /**
     * Get overdue projects
     */
    List<ProjectDTO> getOverdueProjects();
    
    /**
     * Get projects ending soon
     */
    List<ProjectDTO> getProjectsEndingSoon(int days);
    
    /**
     * Project statistics DTO
     */
    class ProjectStatsDTO {
        private long totalProjects;
        private long activeProjects;
        private long completedProjects;
        private long overdueProjects;
        
        // Getters and setters
        public long getTotalProjects() { return totalProjects; }
        public void setTotalProjects(long totalProjects) { this.totalProjects = totalProjects; }
        
        public long getActiveProjects() { return activeProjects; }
        public void setActiveProjects(long activeProjects) { this.activeProjects = activeProjects; }
        
        public long getCompletedProjects() { return completedProjects; }
        public void setCompletedProjects(long completedProjects) { this.completedProjects = completedProjects; }
        
        public long getOverdueProjects() { return overdueProjects; }
        public void setOverdueProjects(long overdueProjects) { this.overdueProjects = overdueProjects; }
    }
}
