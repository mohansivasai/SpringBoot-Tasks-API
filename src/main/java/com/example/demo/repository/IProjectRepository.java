package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Project;
import com.example.demo.model.User;

/**
 * Repository interface for Project entity operations.
 * 
 * @author Mohan Siva Sai T
 * @version 1.0
 * @since 2024
 */
@Repository
public interface IProjectRepository extends JpaRepository<Project, Long> {
    
    /**
     * Find project by UUID
     */
    Optional<Project> findByUuid(String uuid);
    
    /**
     * Find project by project key
     */
    Optional<Project> findByProjectKey(String projectKey);
    
    /**
     * Check if project exists by project key
     */
    boolean existsByProjectKey(String projectKey);
    
    /**
     * Find projects by creator
     */
    List<Project> findByCreatedBy(User createdBy);
    
    /**
     * Find projects by status
     */
    List<Project> findByStatus(Project.ProjectStatus status);
    
    /**
     * Find projects by priority
     */
    List<Project> findByPriority(Project.ProjectPriority priority);
    
    /**
     * Find active projects
     */
    @Query("SELECT p FROM Project p WHERE p.status = 'ACTIVE'")
    List<Project> findActiveProjects();
    
    /**
     * Find projects by creator UUID
     */
    @Query("SELECT p FROM Project p WHERE p.createdBy.uuid = :creatorUuid")
    List<Project> findByCreatedByUuid(@Param("creatorUuid") String creatorUuid);
    
    /**
     * Find projects where user is a member
     */
    @Query("SELECT DISTINCT p FROM Project p JOIN p.members pm WHERE pm.user.uuid = :userUuid AND pm.isActive = true")
    List<Project> findProjectsByMemberUuid(@Param("userUuid") String userUuid);
    
    /**
     * Find projects by name containing
     */
    @Query("SELECT p FROM Project p WHERE p.name LIKE %:name%")
    List<Project> findByNameContaining(@Param("name") String name);
    
    /**
     * Count projects by status
     */
    @Query("SELECT COUNT(p) FROM Project p WHERE p.status = :status")
    long countByStatus(@Param("status") Project.ProjectStatus status);
    
    /**
     * Find overdue projects
     */
    @Query("SELECT p FROM Project p WHERE p.endDate < CURRENT_TIMESTAMP AND p.status != 'COMPLETED'")
    List<Project> findOverdueProjects();
    
    /**
     * Find projects ending soon
     */
    @Query("SELECT p FROM Project p WHERE p.endDate BETWEEN CURRENT_TIMESTAMP AND :endDate AND p.status = 'ACTIVE'")
    List<Project> findProjectsEndingSoon(@Param("endDate") java.time.LocalDateTime endDate);
}
