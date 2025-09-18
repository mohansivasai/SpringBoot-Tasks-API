package com.example.demo.service;

import java.util.List;
import java.util.Map;

import com.example.demo.dto.EnhancedTaskDTO;
import com.example.demo.dto.TaskCommentDTO;
import com.example.demo.dto.TaskAttachmentDTO;

/**
 * Service interface for enhanced Task management operations.
 * 
 * @author Mohan Siva Sai T
 * @version 1.0
 * @since 2024
 */
public interface IEnhancedTaskService {
    
    /**
     * Create a new task
     */
    EnhancedTaskDTO createTask(EnhancedTaskDTO taskDTO, String reporterUuid);
    
    /**
     * Get task by UUID
     */
    EnhancedTaskDTO getTaskByUuid(String uuid);
    
    /**
     * Get task by task key
     */
    EnhancedTaskDTO getTaskByKey(String taskKey);
    
    /**
     * Get all tasks
     */
    List<EnhancedTaskDTO> getAllTasks();
    
    /**
     * Get tasks by project
     */
    List<EnhancedTaskDTO> getTasksByProject(String projectUuid);
    
    /**
     * Get tasks by assignee
     */
    List<EnhancedTaskDTO> getTasksByAssignee(String assigneeUuid);
    
    /**
     * Get tasks by reporter
     */
    List<EnhancedTaskDTO> getTasksByReporter(String reporterUuid);
    
    /**
     * Get tasks by status
     */
    List<EnhancedTaskDTO> getTasksByStatus(String status);
    
    /**
     * Get tasks by priority
     */
    List<EnhancedTaskDTO> getTasksByPriority(String priority);
    
    /**
     * Get tasks by type
     */
    List<EnhancedTaskDTO> getTasksByType(String type);
    
    /**
     * Get tasks by project and status
     */
    List<EnhancedTaskDTO> getTasksByProjectAndStatus(String projectUuid, String status);
    
    /**
     * Get tasks by assignee and status
     */
    List<EnhancedTaskDTO> getTasksByAssigneeAndStatus(String assigneeUuid, String status);
    
    /**
     * Get overdue tasks
     */
    List<EnhancedTaskDTO> getOverdueTasks();
    
    /**
     * Get tasks due soon
     */
    List<EnhancedTaskDTO> getTasksDueSoon(int days);
    
    /**
     * Get unassigned tasks
     */
    List<EnhancedTaskDTO> getUnassignedTasks();
    
    /**
     * Get high priority tasks
     */
    List<EnhancedTaskDTO> getHighPriorityTasks();
    
    /**
     * Search tasks by title
     */
    List<EnhancedTaskDTO> searchTasksByTitle(String title);
    
    /**
     * Update task
     */
    EnhancedTaskDTO updateTask(String uuid, EnhancedTaskDTO taskDTO);
    
    /**
     * Update task status
     */
    EnhancedTaskDTO updateTaskStatus(String uuid, String status);
    
    /**
     * Update task priority
     */
    EnhancedTaskDTO updateTaskPriority(String uuid, String priority);
    
    /**
     * Assign task to user
     */
    EnhancedTaskDTO assignTask(String uuid, String assigneeUuid);
    
    /**
     * Unassign task
     */
    EnhancedTaskDTO unassignTask(String uuid);
    
    /**
     * Update time tracking
     */
    EnhancedTaskDTO updateTimeTracking(String uuid, Double estimatedHours, Double actualHours);
    
    /**
     * Delete task
     */
    void deleteTask(String uuid);
    
    /**
     * Add comment to task
     */
    TaskCommentDTO addComment(String taskUuid, String userUuid, String content);
    
    /**
     * Get task comments
     */
    List<TaskCommentDTO> getTaskComments(String taskUuid);
    
    /**
     * Update comment
     */
    TaskCommentDTO updateComment(Long commentId, String content);
    
    /**
     * Delete comment
     */
    void deleteComment(Long commentId);
    
    /**
     * Upload attachment to task
     */
    TaskAttachmentDTO uploadAttachment(String taskUuid, String userUuid, String fileName, 
                                     String filePath, Long fileSize, String contentType);
    
    /**
     * Get task attachments
     */
    List<TaskAttachmentDTO> getTaskAttachments(String taskUuid);
    
    /**
     * Delete attachment
     */
    void deleteAttachment(Long attachmentId);
    
    /**
     * Get task statistics
     */
    TaskStatsDTO getTaskStats();
    
    /**
     * Get task statistics by project
     */
    TaskStatsDTO getTaskStatsByProject(String projectUuid);
    
    /**
     * Get task statistics by assignee
     */
    TaskStatsDTO getTaskStatsByAssignee(String assigneeUuid);
    
    /**
     * Get task distribution by status
     */
    Map<String, Integer> getTaskDistributionByStatus();
    
    /**
     * Get task distribution by priority
     */
    Map<String, Integer> getTaskDistributionByPriority();
    
    /**
     * Get recent tasks
     */
    List<EnhancedTaskDTO> getRecentTasks(int limit);
    
    /**
     * Task statistics DTO
     */
    class TaskStatsDTO {
        private long totalTasks;
        private long myTasks;
        private long completedTasks;
        private long overdueTasks;
        private long tasksThisWeek;
        private double averageCompletionTime;
        
        // Getters and setters
        public long getTotalTasks() { return totalTasks; }
        public void setTotalTasks(long totalTasks) { this.totalTasks = totalTasks; }
        
        public long getMyTasks() { return myTasks; }
        public void setMyTasks(long myTasks) { this.myTasks = myTasks; }
        
        public long getCompletedTasks() { return completedTasks; }
        public void setCompletedTasks(long completedTasks) { this.completedTasks = completedTasks; }
        
        public long getOverdueTasks() { return overdueTasks; }
        public void setOverdueTasks(long overdueTasks) { this.overdueTasks = overdueTasks; }
        
        public long getTasksThisWeek() { return tasksThisWeek; }
        public void setTasksThisWeek(long tasksThisWeek) { this.tasksThisWeek = tasksThisWeek; }
        
        public double getAverageCompletionTime() { return averageCompletionTime; }
        public void setAverageCompletionTime(double averageCompletionTime) { this.averageCompletionTime = averageCompletionTime; }
    }
}
