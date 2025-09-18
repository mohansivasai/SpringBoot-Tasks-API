package com.example.demo.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.ProjectDTO;
import com.example.demo.dto.ProjectMemberDTO;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Project;
import com.example.demo.model.ProjectMember;
import com.example.demo.model.User;
import com.example.demo.repository.IProjectRepository;
import com.example.demo.repository.IProjectMemberRepository;
import com.example.demo.repository.IUserRepository;
import com.example.demo.service.IProjectService;

/**
 * Service implementation for Project management operations.
 * 
 * @author Mohan Siva Sai T
 * @version 1.0
 * @since 2024
 */
@Service
@Transactional
public class ProjectServiceImpl implements IProjectService {
    
    @Autowired
    private IProjectRepository projectRepository;
    
    @Autowired
    private IProjectMemberRepository projectMemberRepository;
    
    @Autowired
    private IUserRepository userRepository;
    
    @Override
    public ProjectDTO createProject(ProjectDTO projectDTO, String creatorUuid) {
        User creator = userRepository.findByUuid(creatorUuid)
            .orElseThrow(() -> new ResourceNotFoundException("Creator not found with UUID: " + creatorUuid));
        
        // Check if project key already exists
        if (projectRepository.existsByProjectKey(projectDTO.getProjectKey())) {
            throw new IllegalArgumentException("Project with key " + projectDTO.getProjectKey() + " already exists");
        }
        
        Project project = new Project();
        project.setName(projectDTO.getName());
        project.setDescription(projectDTO.getDescription());
        project.setProjectKey(projectDTO.getProjectKey());
        project.setStatus(Project.ProjectStatus.valueOf(projectDTO.getStatus()));
        project.setPriority(Project.ProjectPriority.valueOf(projectDTO.getPriority()));
        project.setCreatedBy(creator);
        project.setStartDate(projectDTO.getStartDate());
        project.setEndDate(projectDTO.getEndDate());
        
        Project savedProject = projectRepository.save(project);
        
        // Add creator as project manager
        addTeamMember(savedProject.getUuid(), creatorUuid, "PROJECT_MANAGER");
        
        return convertToDTO(savedProject);
    }
    
    @Override
    @Transactional(readOnly = true)
    public ProjectDTO getProjectByUuid(String uuid) {
        Project project = projectRepository.findByUuid(uuid)
            .orElseThrow(() -> new ResourceNotFoundException("Project not found with UUID: " + uuid));
        return convertToDTO(project);
    }
    
    @Override
    @Transactional(readOnly = true)
    public ProjectDTO getProjectByKey(String projectKey) {
        Project project = projectRepository.findByProjectKey(projectKey)
            .orElseThrow(() -> new ResourceNotFoundException("Project not found with key: " + projectKey));
        return convertToDTO(project);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ProjectDTO> getAllProjects() {
        return projectRepository.findAll().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ProjectDTO> getProjectsByCreator(String creatorUuid) {
        return projectRepository.findByCreatedByUuid(creatorUuid).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ProjectDTO> getProjectsByMember(String memberUuid) {
        return projectRepository.findProjectsByMemberUuid(memberUuid).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ProjectDTO> getProjectsByStatus(String status) {
        return projectRepository.findByStatus(Project.ProjectStatus.valueOf(status)).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ProjectDTO> getProjectsByPriority(String priority) {
        return projectRepository.findByPriority(Project.ProjectPriority.valueOf(priority)).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ProjectDTO> getActiveProjects() {
        return projectRepository.findActiveProjects().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ProjectDTO> searchProjectsByName(String name) {
        return projectRepository.findByNameContaining(name).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public ProjectDTO updateProject(String uuid, ProjectDTO projectDTO) {
        Project project = projectRepository.findByUuid(uuid)
            .orElseThrow(() -> new ResourceNotFoundException("Project not found with UUID: " + uuid));
        
        project.setName(projectDTO.getName());
        project.setDescription(projectDTO.getDescription());
        project.setStatus(Project.ProjectStatus.valueOf(projectDTO.getStatus()));
        project.setPriority(Project.ProjectPriority.valueOf(projectDTO.getPriority()));
        project.setStartDate(projectDTO.getStartDate());
        project.setEndDate(projectDTO.getEndDate());
        
        Project savedProject = projectRepository.save(project);
        return convertToDTO(savedProject);
    }
    
    @Override
    public ProjectDTO updateProjectStatus(String uuid, String status) {
        Project project = projectRepository.findByUuid(uuid)
            .orElseThrow(() -> new ResourceNotFoundException("Project not found with UUID: " + uuid));
        
        project.setStatus(Project.ProjectStatus.valueOf(status));
        Project savedProject = projectRepository.save(project);
        return convertToDTO(savedProject);
    }
    
    @Override
    public ProjectDTO updateProjectPriority(String uuid, String priority) {
        Project project = projectRepository.findByUuid(uuid)
            .orElseThrow(() -> new ResourceNotFoundException("Project not found with UUID: " + uuid));
        
        project.setPriority(Project.ProjectPriority.valueOf(priority));
        Project savedProject = projectRepository.save(project);
        return convertToDTO(savedProject);
    }
    
    @Override
    public void deleteProject(String uuid) {
        Project project = projectRepository.findByUuid(uuid)
            .orElseThrow(() -> new ResourceNotFoundException("Project not found with UUID: " + uuid));
        
        projectRepository.delete(project);
    }
    
    @Override
    public ProjectMemberDTO addTeamMember(String projectUuid, String userUuid, String role) {
        Project project = projectRepository.findByUuid(projectUuid)
            .orElseThrow(() -> new ResourceNotFoundException("Project not found with UUID: " + projectUuid));
        
        User user = userRepository.findByUuid(userUuid)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with UUID: " + userUuid));
        
        // Check if user is already a member
        Optional<ProjectMember> existingMember = projectMemberRepository.findByProjectAndUser(project, user);
        if (existingMember.isPresent()) {
            throw new IllegalArgumentException("User is already a member of this project");
        }
        
        ProjectMember member = new ProjectMember();
        member.setProject(project);
        member.setUser(user);
        member.setRole(ProjectMember.ProjectRole.valueOf(role));
        member.setJoinedAt(LocalDateTime.now());
        member.setIsActive(true);
        
        ProjectMember savedMember = projectMemberRepository.save(member);
        return convertMemberToDTO(savedMember);
    }
    
    @Override
    public void removeTeamMember(String projectUuid, String userUuid) {
        Project project = projectRepository.findByUuid(projectUuid)
            .orElseThrow(() -> new ResourceNotFoundException("Project not found with UUID: " + projectUuid));
        
        User user = userRepository.findByUuid(userUuid)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with UUID: " + userUuid));
        
        ProjectMember member = projectMemberRepository.findByProjectAndUser(project, user)
            .orElseThrow(() -> new ResourceNotFoundException("User is not a member of this project"));
        
        projectMemberRepository.delete(member);
    }
    
    @Override
    public ProjectMemberDTO updateTeamMemberRole(String projectUuid, String userUuid, String role) {
        Project project = projectRepository.findByUuid(projectUuid)
            .orElseThrow(() -> new ResourceNotFoundException("Project not found with UUID: " + projectUuid));
        
        User user = userRepository.findByUuid(userUuid)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with UUID: " + userUuid));
        
        ProjectMember member = projectMemberRepository.findByProjectAndUser(project, user)
            .orElseThrow(() -> new ResourceNotFoundException("User is not a member of this project"));
        
        member.setRole(ProjectMember.ProjectRole.valueOf(role));
        ProjectMember savedMember = projectMemberRepository.save(member);
        return convertMemberToDTO(savedMember);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ProjectMemberDTO> getProjectMembers(String projectUuid) {
        return projectMemberRepository.findActiveMembersByProjectUuid(projectUuid).stream()
            .map(this::convertMemberToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public boolean isUserProjectMember(String projectUuid, String userUuid) {
        return projectMemberRepository.isUserMemberOfProject(projectUuid, userUuid);
    }
    
    @Override
    @Transactional(readOnly = true)
    public ProjectStatsDTO getProjectStats() {
        ProjectStatsDTO stats = new ProjectStatsDTO();
        stats.setTotalProjects(projectRepository.count());
        stats.setActiveProjects(projectRepository.countByStatus(Project.ProjectStatus.ACTIVE));
        stats.setCompletedProjects(projectRepository.countByStatus(Project.ProjectStatus.COMPLETED));
        stats.setOverdueProjects(projectRepository.findOverdueProjects().size());
        return stats;
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ProjectDTO> getOverdueProjects() {
        return projectRepository.findOverdueProjects().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ProjectDTO> getProjectsEndingSoon(int days) {
        LocalDateTime endDate = LocalDateTime.now().plusDays(days);
        return projectRepository.findProjectsEndingSoon(endDate).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    private ProjectDTO convertToDTO(Project project) {
        ProjectDTO dto = new ProjectDTO();
        dto.setUuid(project.getUuid());
        dto.setName(project.getName());
        dto.setDescription(project.getDescription());
        dto.setProjectKey(project.getProjectKey());
        dto.setStatus(project.getStatus().name());
        dto.setPriority(project.getPriority().name());
        dto.setCreatedByUuid(project.getCreatedBy().getUuid());
        dto.setCreatedByName(project.getCreatedBy().getFirstName() + " " + project.getCreatedBy().getLastName());
        dto.setStartDate(project.getStartDate());
        dto.setEndDate(project.getEndDate());
        dto.setCreatedAt(project.getCreatedAt());
        dto.setUpdatedAt(project.getUpdatedAt());
        
        // Set member count
        dto.setMemberCount((int) projectMemberRepository.countActiveMembersByProjectUuid(project.getUuid()));
        
        return dto;
    }
    
    private ProjectMemberDTO convertMemberToDTO(ProjectMember member) {
        ProjectMemberDTO dto = new ProjectMemberDTO();
        dto.setId(member.getId());
        dto.setProjectUuid(member.getProject().getUuid());
        dto.setProjectName(member.getProject().getName());
        dto.setUserUuid(member.getUser().getUuid());
        dto.setUserName(member.getUser().getFirstName() + " " + member.getUser().getLastName());
        dto.setUserEmail(member.getUser().getEmail());
        dto.setRole(member.getRole().name());
        dto.setJoinedAt(member.getJoinedAt());
        dto.setIsActive(member.getIsActive());
        return dto;
    }
}
