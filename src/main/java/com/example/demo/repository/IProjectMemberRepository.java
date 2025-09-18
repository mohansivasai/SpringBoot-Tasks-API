package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Project;
import com.example.demo.model.ProjectMember;
import com.example.demo.model.User;

/**
 * Repository interface for ProjectMember entity operations.
 * 
 * @author Mohan Siva Sai T
 * @version 1.0
 * @since 2024
 */
@Repository
public interface IProjectMemberRepository extends JpaRepository<ProjectMember, Long> {
    
    /**
     * Find project members by project
     */
    List<ProjectMember> findByProject(Project project);
    
    /**
     * Find project members by user
     */
    List<ProjectMember> findByUser(User user);
    
    /**
     * Find project members by project UUID
     */
    @Query("SELECT pm FROM ProjectMember pm WHERE pm.project.uuid = :projectUuid")
    List<ProjectMember> findByProjectUuid(@Param("projectUuid") String projectUuid);
    
    /**
     * Find project members by user UUID
     */
    @Query("SELECT pm FROM ProjectMember pm WHERE pm.user.uuid = :userUuid")
    List<ProjectMember> findByUserUuid(@Param("userUuid") String userUuid);
    
    /**
     * Find active project members by project
     */
    @Query("SELECT pm FROM ProjectMember pm WHERE pm.project = :project AND pm.isActive = true")
    List<ProjectMember> findActiveMembersByProject(@Param("project") Project project);
    
    /**
     * Find active project members by project UUID
     */
    @Query("SELECT pm FROM ProjectMember pm WHERE pm.project.uuid = :projectUuid AND pm.isActive = true")
    List<ProjectMember> findActiveMembersByProjectUuid(@Param("projectUuid") String projectUuid);
    
    /**
     * Find project member by project and user
     */
    Optional<ProjectMember> findByProjectAndUser(Project project, User user);
    
    /**
     * Find project member by project UUID and user UUID
     */
    @Query("SELECT pm FROM ProjectMember pm WHERE pm.project.uuid = :projectUuid AND pm.user.uuid = :userUuid")
    Optional<ProjectMember> findByProjectUuidAndUserUuid(@Param("projectUuid") String projectUuid, @Param("userUuid") String userUuid);
    
    /**
     * Find project members by role
     */
    List<ProjectMember> findByRole(ProjectMember.ProjectRole role);
    
    /**
     * Find project members by project and role
     */
    List<ProjectMember> findByProjectAndRole(Project project, ProjectMember.ProjectRole role);
    
    /**
     * Count active members by project
     */
    @Query("SELECT COUNT(pm) FROM ProjectMember pm WHERE pm.project.uuid = :projectUuid AND pm.isActive = true")
    long countActiveMembersByProjectUuid(@Param("projectUuid") String projectUuid);
    
    /**
     * Check if user is member of project
     */
    @Query("SELECT COUNT(pm) > 0 FROM ProjectMember pm WHERE pm.project.uuid = :projectUuid AND pm.user.uuid = :userUuid AND pm.isActive = true")
    boolean isUserMemberOfProject(@Param("projectUuid") String projectUuid, @Param("userUuid") String userUuid);
    
    /**
     * Find projects where user has specific role
     */
    @Query("SELECT pm.project FROM ProjectMember pm WHERE pm.user.uuid = :userUuid AND pm.role = :role AND pm.isActive = true")
    List<Project> findProjectsByUserRole(@Param("userUuid") String userUuid, @Param("role") ProjectMember.ProjectRole role);
}
