package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.ProjectDTO;
import com.example.demo.dto.ProjectMemberDTO;
import com.example.demo.service.IProjectService;
import com.example.demo.service.IProjectService.ProjectStatsDTO;

/**
 * REST Controller for Project Management API.
 * 
 * This controller provides RESTful endpoints for managing projects in the enterprise system.
 * 
 * @author Mohan Siva Sai T
 * @version 1.0
 * @since 2024
 */
@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    
    @Autowired
    private IProjectService projectService;
    
    /**
     * Create a new project
     */
    @PostMapping
    public ResponseEntity<ProjectDTO> createProject(@RequestBody ProjectDTO projectDTO, 
                                                   @RequestParam String creatorUuid) {
        ProjectDTO createdProject = projectService.createProject(projectDTO, creatorUuid);
        return new ResponseEntity<>(createdProject, HttpStatus.CREATED);
    }
    
    /**
     * Get project by UUID
     */
    @GetMapping("/{uuid}")
    public ResponseEntity<ProjectDTO> getProjectByUuid(@PathVariable String uuid) {
        ProjectDTO project = projectService.getProjectByUuid(uuid);
        return ResponseEntity.ok(project);
    }
    
    /**
     * Get project by project key
     */
    @GetMapping("/key/{projectKey}")
    public ResponseEntity<ProjectDTO> getProjectByKey(@PathVariable String projectKey) {
        ProjectDTO project = projectService.getProjectByKey(projectKey);
        return ResponseEntity.ok(project);
    }
    
    /**
     * Get all projects
     */
    @GetMapping
    public ResponseEntity<List<ProjectDTO>> getAllProjects() {
        List<ProjectDTO> projects = projectService.getAllProjects();
        return ResponseEntity.ok(projects);
    }
    
    /**
     * Get projects by creator
     */
    @GetMapping("/creator/{creatorUuid}")
    public ResponseEntity<List<ProjectDTO>> getProjectsByCreator(@PathVariable String creatorUuid) {
        List<ProjectDTO> projects = projectService.getProjectsByCreator(creatorUuid);
        return ResponseEntity.ok(projects);
    }
    
    /**
     * Get projects by member
     */
    @GetMapping("/member/{memberUuid}")
    public ResponseEntity<List<ProjectDTO>> getProjectsByMember(@PathVariable String memberUuid) {
        List<ProjectDTO> projects = projectService.getProjectsByMember(memberUuid);
        return ResponseEntity.ok(projects);
    }
    
    /**
     * Get projects by status
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<ProjectDTO>> getProjectsByStatus(@PathVariable String status) {
        List<ProjectDTO> projects = projectService.getProjectsByStatus(status);
        return ResponseEntity.ok(projects);
    }
    
    /**
     * Get projects by priority
     */
    @GetMapping("/priority/{priority}")
    public ResponseEntity<List<ProjectDTO>> getProjectsByPriority(@PathVariable String priority) {
        List<ProjectDTO> projects = projectService.getProjectsByPriority(priority);
        return ResponseEntity.ok(projects);
    }
    
    /**
     * Get active projects
     */
    @GetMapping("/active")
    public ResponseEntity<List<ProjectDTO>> getActiveProjects() {
        List<ProjectDTO> projects = projectService.getActiveProjects();
        return ResponseEntity.ok(projects);
    }
    
    /**
     * Search projects by name
     */
    @GetMapping("/search")
    public ResponseEntity<List<ProjectDTO>> searchProjectsByName(@RequestParam String name) {
        List<ProjectDTO> projects = projectService.searchProjectsByName(name);
        return ResponseEntity.ok(projects);
    }
    
    /**
     * Update project
     */
    @PutMapping("/{uuid}")
    public ResponseEntity<ProjectDTO> updateProject(@PathVariable String uuid, @RequestBody ProjectDTO projectDTO) {
        ProjectDTO updatedProject = projectService.updateProject(uuid, projectDTO);
        return ResponseEntity.ok(updatedProject);
    }
    
    /**
     * Update project status
     */
    @PutMapping("/{uuid}/status")
    public ResponseEntity<ProjectDTO> updateProjectStatus(@PathVariable String uuid, @RequestParam String status) {
        ProjectDTO updatedProject = projectService.updateProjectStatus(uuid, status);
        return ResponseEntity.ok(updatedProject);
    }
    
    /**
     * Update project priority
     */
    @PutMapping("/{uuid}/priority")
    public ResponseEntity<ProjectDTO> updateProjectPriority(@PathVariable String uuid, @RequestParam String priority) {
        ProjectDTO updatedProject = projectService.updateProjectPriority(uuid, priority);
        return ResponseEntity.ok(updatedProject);
    }
    
    /**
     * Delete project
     */
    @DeleteMapping("/{uuid}")
    public ResponseEntity<Void> deleteProject(@PathVariable String uuid) {
        projectService.deleteProject(uuid);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * Add team member to project
     */
    @PostMapping("/{projectUuid}/members")
    public ResponseEntity<ProjectMemberDTO> addTeamMember(@PathVariable String projectUuid,
                                                        @RequestParam String userUuid,
                                                        @RequestParam String role) {
        ProjectMemberDTO member = projectService.addTeamMember(projectUuid, userUuid, role);
        return new ResponseEntity<>(member, HttpStatus.CREATED);
    }
    
    /**
     * Remove team member from project
     */
    @DeleteMapping("/{projectUuid}/members/{userUuid}")
    public ResponseEntity<Void> removeTeamMember(@PathVariable String projectUuid, @PathVariable String userUuid) {
        projectService.removeTeamMember(projectUuid, userUuid);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * Update team member role
     */
    @PutMapping("/{projectUuid}/members/{userUuid}/role")
    public ResponseEntity<ProjectMemberDTO> updateTeamMemberRole(@PathVariable String projectUuid,
                                                               @PathVariable String userUuid,
                                                               @RequestParam String role) {
        ProjectMemberDTO member = projectService.updateTeamMemberRole(projectUuid, userUuid, role);
        return ResponseEntity.ok(member);
    }
    
    /**
     * Get project members
     */
    @GetMapping("/{projectUuid}/members")
    public ResponseEntity<List<ProjectMemberDTO>> getProjectMembers(@PathVariable String projectUuid) {
        List<ProjectMemberDTO> members = projectService.getProjectMembers(projectUuid);
        return ResponseEntity.ok(members);
    }
    
    /**
     * Check if user is project member
     */
    @GetMapping("/{projectUuid}/members/{userUuid}/exists")
    public ResponseEntity<Boolean> isUserProjectMember(@PathVariable String projectUuid, @PathVariable String userUuid) {
        boolean isMember = projectService.isUserProjectMember(projectUuid, userUuid);
        return ResponseEntity.ok(isMember);
    }
    
    /**
     * Get project statistics
     */
    @GetMapping("/stats")
    public ResponseEntity<ProjectStatsDTO> getProjectStats() {
        ProjectStatsDTO stats = projectService.getProjectStats();
        return ResponseEntity.ok(stats);
    }
    
    /**
     * Get overdue projects
     */
    @GetMapping("/overdue")
    public ResponseEntity<List<ProjectDTO>> getOverdueProjects() {
        List<ProjectDTO> projects = projectService.getOverdueProjects();
        return ResponseEntity.ok(projects);
    }
    
    /**
     * Get projects ending soon
     */
    @GetMapping("/ending-soon")
    public ResponseEntity<List<ProjectDTO>> getProjectsEndingSoon(@RequestParam(defaultValue = "7") int days) {
        List<ProjectDTO> projects = projectService.getProjectsEndingSoon(days);
        return ResponseEntity.ok(projects);
    }
}
