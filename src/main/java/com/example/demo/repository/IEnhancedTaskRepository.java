package com.example.demo.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Project;
import com.example.demo.model.Task;
import com.example.demo.model.User;

/**
 * Repository interface for enhanced Task entity operations.
 * 
 * @author Mohan Siva Sai T
 * @version 1.0
 * @since 2024
 */
@Repository
public interface IEnhancedTaskRepository extends JpaRepository<Task, Long> {
    
    /**
     * Find task by UUID
     */
    Optional<Task> findByUuid(String uuid);
    
    /**
     * Find task by task key
     */
    Optional<Task> findByTaskKey(String taskKey);
    
    /**
     * Check if task exists by task key
     */
    boolean existsByTaskKey(String taskKey);
    
    /**
     * Find tasks by project
     */
    List<Task> findByProject(Project project);
    
    /**
     * Find tasks by project UUID
     */
    @Query("SELECT t FROM Task t WHERE t.project.uuid = :projectUuid")
    List<Task> findByProjectUuid(@Param("projectUuid") String projectUuid);
    
    /**
     * Find tasks by assignee
     */
    List<Task> findByAssignee(User assignee);
    
    /**
     * Find tasks by assignee UUID
     */
    @Query("SELECT t FROM Task t WHERE t.assignee.uuid = :assigneeUuid")
    List<Task> findByAssigneeUuid(@Param("assigneeUuid") String assigneeUuid);
    
    /**
     * Find tasks by reporter
     */
    List<Task> findByReporter(User reporter);
    
    /**
     * Find tasks by reporter UUID
     */
    @Query("SELECT t FROM Task t WHERE t.reporter.uuid = :reporterUuid")
    List<Task> findByReporterUuid(@Param("reporterUuid") String reporterUuid);
    
    /**
     * Find tasks by status
     */
    List<Task> findByStatus(Task.TaskStatus status);
    
    /**
     * Find tasks by priority
     */
    List<Task> findByPriority(Task.TaskPriority priority);
    
    /**
     * Find tasks by type
     */
    List<Task> findByType(Task.TaskType type);
    
    /**
     * Find tasks by project and status
     */
    List<Task> findByProjectAndStatus(Project project, Task.TaskStatus status);
    
    /**
     * Find tasks by project UUID and status
     */
    @Query("SELECT t FROM Task t WHERE t.project.uuid = :projectUuid AND t.status = :status")
    List<Task> findByProjectUuidAndStatus(@Param("projectUuid") String projectUuid, @Param("status") Task.TaskStatus status);
    
    /**
     * Find tasks by assignee and status
     */
    List<Task> findByAssigneeAndStatus(User assignee, Task.TaskStatus status);
    
    /**
     * Find tasks by assignee UUID and status
     */
    @Query("SELECT t FROM Task t WHERE t.assignee.uuid = :assigneeUuid AND t.status = :status")
    List<Task> findByAssigneeUuidAndStatus(@Param("assigneeUuid") String assigneeUuid, @Param("status") Task.TaskStatus status);
    
    /**
     * Find overdue tasks
     */
    @Query("SELECT t FROM Task t WHERE t.dueDate < CURRENT_TIMESTAMP AND t.status NOT IN ('DONE', 'CANCELLED')")
    List<Task> findOverdueTasks();
    
    /**
     * Find tasks due soon
     */
    @Query("SELECT t FROM Task t WHERE t.dueDate BETWEEN CURRENT_TIMESTAMP AND :endDate AND t.status NOT IN ('DONE', 'CANCELLED')")
    List<Task> findTasksDueSoon(@Param("endDate") LocalDateTime endDate);
    
    /**
     * Find tasks by assignee and project
     */
    List<Task> findByAssigneeAndProject(User assignee, Project project);
    
    /**
     * Find tasks by assignee UUID and project UUID
     */
    @Query("SELECT t FROM Task t WHERE t.assignee.uuid = :assigneeUuid AND t.project.uuid = :projectUuid")
    List<Task> findByAssigneeUuidAndProjectUuid(@Param("assigneeUuid") String assigneeUuid, @Param("projectUuid") String projectUuid);
    
    /**
     * Find tasks created by user
     */
    @Query("SELECT t FROM Task t WHERE t.reporter.uuid = :reporterUuid")
    List<Task> findTasksCreatedByUser(@Param("reporterUuid") String reporterUuid);
    
    /**
     * Find tasks by title containing
     */
    @Query("SELECT t FROM Task t WHERE t.title LIKE %:title%")
    List<Task> findByTitleContaining(@Param("title") String title);
    
    /**
     * Count tasks by status
     */
    @Query("SELECT COUNT(t) FROM Task t WHERE t.status = :status")
    long countByStatus(@Param("status") Task.TaskStatus status);
    
    /**
     * Count tasks by project
     */
    @Query("SELECT COUNT(t) FROM Task t WHERE t.project.uuid = :projectUuid")
    long countByProjectUuid(@Param("projectUuid") String projectUuid);
    
    /**
     * Count tasks by assignee
     */
    @Query("SELECT COUNT(t) FROM Task t WHERE t.assignee.uuid = :assigneeUuid")
    long countByAssigneeUuid(@Param("assigneeUuid") String assigneeUuid);
    
    /**
     * Count tasks by priority
     */
    @Query("SELECT COUNT(t) FROM Task t WHERE t.priority = :priority")
    long countByPriority(@Param("priority") Task.TaskPriority priority);
    
    /**
     * Find recent tasks
     */
    @Query("SELECT t FROM Task t WHERE t.createdAt >= :since ORDER BY t.createdAt DESC")
    List<Task> findRecentTasks(@Param("since") LocalDateTime since);
    
    /**
     * Find tasks with high priority
     */
    @Query("SELECT t FROM Task t WHERE t.priority IN ('HIGH', 'HIGHEST', 'CRITICAL') AND t.status NOT IN ('DONE', 'CANCELLED')")
    List<Task> findHighPriorityTasks();
    
    /**
     * Find tasks by story points range
     */
    @Query("SELECT t FROM Task t WHERE t.storyPoints BETWEEN :minPoints AND :maxPoints")
    List<Task> findByStoryPointsRange(@Param("minPoints") Integer minPoints, @Param("maxPoints") Integer maxPoints);
    
    /**
     * Find tasks with no assignee
     */
    @Query("SELECT t FROM Task t WHERE t.assignee IS NULL AND t.status NOT IN ('DONE', 'CANCELLED')")
    List<Task> findUnassignedTasks();
    
    /**
     * Find tasks by project and assignee
     */
    @Query("SELECT t FROM Task t WHERE t.project.uuid = :projectUuid AND t.assignee.uuid = :assigneeUuid")
    List<Task> findByProjectUuidAndAssigneeUuid(@Param("projectUuid") String projectUuid, @Param("assigneeUuid") String assigneeUuid);
}
