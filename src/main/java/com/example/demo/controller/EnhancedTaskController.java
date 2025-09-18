package com.example.demo.controller;

import java.util.List;
import java.util.Map;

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

import com.example.demo.dto.EnhancedTaskDTO;
import com.example.demo.dto.TaskCommentDTO;
import com.example.demo.dto.TaskAttachmentDTO;
import com.example.demo.service.IEnhancedTaskService;
import com.example.demo.service.IEnhancedTaskService.TaskStatsDTO;

/**
 * REST Controller for Enhanced Task Management API.
 * 
 * This controller provides comprehensive RESTful endpoints for managing tasks
 * in the enterprise system with full collaboration features.
 * 
 * @author Mohan Siva Sai T
 * @version 1.0
 * @since 2024
 */
@RestController
@RequestMapping("/api/tasks")
public class EnhancedTaskController {
    
    @Autowired
    private IEnhancedTaskService taskService;
    
    /**
     * Create a new task
     */
    @PostMapping
    public ResponseEntity<EnhancedTaskDTO> createTask(@RequestBody EnhancedTaskDTO taskDTO,
                                                    @RequestParam String reporterUuid) {
        EnhancedTaskDTO createdTask = taskService.createTask(taskDTO, reporterUuid);
        return new ResponseEntity<>(createdTask, HttpStatus.CREATED);
    }
    
    /**
     * Get task by UUID
     */
    @GetMapping("/{uuid}")
    public ResponseEntity<EnhancedTaskDTO> getTaskByUuid(@PathVariable String uuid) {
        EnhancedTaskDTO task = taskService.getTaskByUuid(uuid);
        return ResponseEntity.ok(task);
    }
    
    /**
     * Get task by task key
     */
    @GetMapping("/key/{taskKey}")
    public ResponseEntity<EnhancedTaskDTO> getTaskByKey(@PathVariable String taskKey) {
        EnhancedTaskDTO task = taskService.getTaskByKey(taskKey);
        return ResponseEntity.ok(task);
    }
    
    /**
     * Get all tasks
     */
    @GetMapping
    public ResponseEntity<List<EnhancedTaskDTO>> getAllTasks() {
        List<EnhancedTaskDTO> tasks = taskService.getAllTasks();
        return ResponseEntity.ok(tasks);
    }
    
    /**
     * Get tasks by project
     */
    @GetMapping("/project/{projectUuid}")
    public ResponseEntity<List<EnhancedTaskDTO>> getTasksByProject(@PathVariable String projectUuid) {
        List<EnhancedTaskDTO> tasks = taskService.getTasksByProject(projectUuid);
        return ResponseEntity.ok(tasks);
    }
    
    /**
     * Get tasks by assignee
     */
    @GetMapping("/assignee/{assigneeUuid}")
    public ResponseEntity<List<EnhancedTaskDTO>> getTasksByAssignee(@PathVariable String assigneeUuid) {
        List<EnhancedTaskDTO> tasks = taskService.getTasksByAssignee(assigneeUuid);
        return ResponseEntity.ok(tasks);
    }
    
    /**
     * Get tasks by reporter
     */
    @GetMapping("/reporter/{reporterUuid}")
    public ResponseEntity<List<EnhancedTaskDTO>> getTasksByReporter(@PathVariable String reporterUuid) {
        List<EnhancedTaskDTO> tasks = taskService.getTasksByReporter(reporterUuid);
        return ResponseEntity.ok(tasks);
    }
    
    /**
     * Get tasks by status
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<EnhancedTaskDTO>> getTasksByStatus(@PathVariable String status) {
        List<EnhancedTaskDTO> tasks = taskService.getTasksByStatus(status);
        return ResponseEntity.ok(tasks);
    }
    
    /**
     * Get tasks by priority
     */
    @GetMapping("/priority/{priority}")
    public ResponseEntity<List<EnhancedTaskDTO>> getTasksByPriority(@PathVariable String priority) {
        List<EnhancedTaskDTO> tasks = taskService.getTasksByPriority(priority);
        return ResponseEntity.ok(tasks);
    }
    
    /**
     * Get tasks by type
     */
    @GetMapping("/type/{type}")
    public ResponseEntity<List<EnhancedTaskDTO>> getTasksByType(@PathVariable String type) {
        List<EnhancedTaskDTO> tasks = taskService.getTasksByType(type);
        return ResponseEntity.ok(tasks);
    }
    
    /**
     * Get tasks by project and status
     */
    @GetMapping("/project/{projectUuid}/status/{status}")
    public ResponseEntity<List<EnhancedTaskDTO>> getTasksByProjectAndStatus(@PathVariable String projectUuid,
                                                                           @PathVariable String status) {
        List<EnhancedTaskDTO> tasks = taskService.getTasksByProjectAndStatus(projectUuid, status);
        return ResponseEntity.ok(tasks);
    }
    
    /**
     * Get tasks by assignee and status
     */
    @GetMapping("/assignee/{assigneeUuid}/status/{status}")
    public ResponseEntity<List<EnhancedTaskDTO>> getTasksByAssigneeAndStatus(@PathVariable String assigneeUuid,
                                                                            @PathVariable String status) {
        List<EnhancedTaskDTO> tasks = taskService.getTasksByAssigneeAndStatus(assigneeUuid, status);
        return ResponseEntity.ok(tasks);
    }
    
    /**
     * Get overdue tasks
     */
    @GetMapping("/overdue")
    public ResponseEntity<List<EnhancedTaskDTO>> getOverdueTasks() {
        List<EnhancedTaskDTO> tasks = taskService.getOverdueTasks();
        return ResponseEntity.ok(tasks);
    }
    
    /**
     * Get tasks due soon
     */
    @GetMapping("/due-soon")
    public ResponseEntity<List<EnhancedTaskDTO>> getTasksDueSoon(@RequestParam(defaultValue = "7") int days) {
        List<EnhancedTaskDTO> tasks = taskService.getTasksDueSoon(days);
        return ResponseEntity.ok(tasks);
    }
    
    /**
     * Get unassigned tasks
     */
    @GetMapping("/unassigned")
    public ResponseEntity<List<EnhancedTaskDTO>> getUnassignedTasks() {
        List<EnhancedTaskDTO> tasks = taskService.getUnassignedTasks();
        return ResponseEntity.ok(tasks);
    }
    
    /**
     * Get high priority tasks
     */
    @GetMapping("/high-priority")
    public ResponseEntity<List<EnhancedTaskDTO>> getHighPriorityTasks() {
        List<EnhancedTaskDTO> tasks = taskService.getHighPriorityTasks();
        return ResponseEntity.ok(tasks);
    }
    
    /**
     * Search tasks by title
     */
    @GetMapping("/search")
    public ResponseEntity<List<EnhancedTaskDTO>> searchTasksByTitle(@RequestParam String title) {
        List<EnhancedTaskDTO> tasks = taskService.searchTasksByTitle(title);
        return ResponseEntity.ok(tasks);
    }
    
    /**
     * Update task
     */
    @PutMapping("/{uuid}")
    public ResponseEntity<EnhancedTaskDTO> updateTask(@PathVariable String uuid, @RequestBody EnhancedTaskDTO taskDTO) {
        EnhancedTaskDTO updatedTask = taskService.updateTask(uuid, taskDTO);
        return ResponseEntity.ok(updatedTask);
    }
    
    /**
     * Update task status
     */
    @PutMapping("/{uuid}/status")
    public ResponseEntity<EnhancedTaskDTO> updateTaskStatus(@PathVariable String uuid, @RequestParam String status) {
        EnhancedTaskDTO updatedTask = taskService.updateTaskStatus(uuid, status);
        return ResponseEntity.ok(updatedTask);
    }
    
    /**
     * Update task priority
     */
    @PutMapping("/{uuid}/priority")
    public ResponseEntity<EnhancedTaskDTO> updateTaskPriority(@PathVariable String uuid, @RequestParam String priority) {
        EnhancedTaskDTO updatedTask = taskService.updateTaskPriority(uuid, priority);
        return ResponseEntity.ok(updatedTask);
    }
    
    /**
     * Assign task to user
     */
    @PutMapping("/{uuid}/assign")
    public ResponseEntity<EnhancedTaskDTO> assignTask(@PathVariable String uuid, @RequestParam String assigneeUuid) {
        EnhancedTaskDTO updatedTask = taskService.assignTask(uuid, assigneeUuid);
        return ResponseEntity.ok(updatedTask);
    }
    
    /**
     * Unassign task
     */
    @PutMapping("/{uuid}/unassign")
    public ResponseEntity<EnhancedTaskDTO> unassignTask(@PathVariable String uuid) {
        EnhancedTaskDTO updatedTask = taskService.unassignTask(uuid);
        return ResponseEntity.ok(updatedTask);
    }
    
    /**
     * Update time tracking
     */
    @PutMapping("/{uuid}/time-tracking")
    public ResponseEntity<EnhancedTaskDTO> updateTimeTracking(@PathVariable String uuid,
                                                            @RequestParam Double estimatedHours,
                                                            @RequestParam Double actualHours) {
        EnhancedTaskDTO updatedTask = taskService.updateTimeTracking(uuid, estimatedHours, actualHours);
        return ResponseEntity.ok(updatedTask);
    }
    
    /**
     * Delete task
     */
    @DeleteMapping("/{uuid}")
    public ResponseEntity<Void> deleteTask(@PathVariable String uuid) {
        taskService.deleteTask(uuid);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * Add comment to task
     */
    @PostMapping("/{taskUuid}/comments")
    public ResponseEntity<TaskCommentDTO> addComment(@PathVariable String taskUuid,
                                                   @RequestParam String userUuid,
                                                   @RequestParam String content) {
        TaskCommentDTO comment = taskService.addComment(taskUuid, userUuid, content);
        return new ResponseEntity<>(comment, HttpStatus.CREATED);
    }
    
    /**
     * Get task comments
     */
    @GetMapping("/{taskUuid}/comments")
    public ResponseEntity<List<TaskCommentDTO>> getTaskComments(@PathVariable String taskUuid) {
        List<TaskCommentDTO> comments = taskService.getTaskComments(taskUuid);
        return ResponseEntity.ok(comments);
    }
    
    /**
     * Update comment
     */
    @PutMapping("/comments/{commentId}")
    public ResponseEntity<TaskCommentDTO> updateComment(@PathVariable Long commentId, @RequestParam String content) {
        TaskCommentDTO comment = taskService.updateComment(commentId, content);
        return ResponseEntity.ok(comment);
    }
    
    /**
     * Delete comment
     */
    @DeleteMapping("/comments/{commentId}")
    public ResponseEntity<Void> deleteComment(@PathVariable Long commentId) {
        taskService.deleteComment(commentId);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * Upload attachment to task
     */
    @PostMapping("/{taskUuid}/attachments")
    public ResponseEntity<TaskAttachmentDTO> uploadAttachment(@PathVariable String taskUuid,
                                                           @RequestParam String userUuid,
                                                           @RequestParam String fileName,
                                                           @RequestParam String filePath,
                                                           @RequestParam Long fileSize,
                                                           @RequestParam String contentType) {
        TaskAttachmentDTO attachment = taskService.uploadAttachment(taskUuid, userUuid, fileName, filePath, fileSize, contentType);
        return new ResponseEntity<>(attachment, HttpStatus.CREATED);
    }
    
    /**
     * Get task attachments
     */
    @GetMapping("/{taskUuid}/attachments")
    public ResponseEntity<List<TaskAttachmentDTO>> getTaskAttachments(@PathVariable String taskUuid) {
        List<TaskAttachmentDTO> attachments = taskService.getTaskAttachments(taskUuid);
        return ResponseEntity.ok(attachments);
    }
    
    /**
     * Delete attachment
     */
    @DeleteMapping("/attachments/{attachmentId}")
    public ResponseEntity<Void> deleteAttachment(@PathVariable Long attachmentId) {
        taskService.deleteAttachment(attachmentId);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * Get task statistics
     */
    @GetMapping("/stats")
    public ResponseEntity<TaskStatsDTO> getTaskStats() {
        TaskStatsDTO stats = taskService.getTaskStats();
        return ResponseEntity.ok(stats);
    }
    
    /**
     * Get task statistics by project
     */
    @GetMapping("/stats/project/{projectUuid}")
    public ResponseEntity<TaskStatsDTO> getTaskStatsByProject(@PathVariable String projectUuid) {
        TaskStatsDTO stats = taskService.getTaskStatsByProject(projectUuid);
        return ResponseEntity.ok(stats);
    }
    
    /**
     * Get task statistics by assignee
     */
    @GetMapping("/stats/assignee/{assigneeUuid}")
    public ResponseEntity<TaskStatsDTO> getTaskStatsByAssignee(@PathVariable String assigneeUuid) {
        TaskStatsDTO stats = taskService.getTaskStatsByAssignee(assigneeUuid);
        return ResponseEntity.ok(stats);
    }
    
    /**
     * Get task distribution by status
     */
    @GetMapping("/distribution/status")
    public ResponseEntity<Map<String, Integer>> getTaskDistributionByStatus() {
        Map<String, Integer> distribution = taskService.getTaskDistributionByStatus();
        return ResponseEntity.ok(distribution);
    }
    
    /**
     * Get task distribution by priority
     */
    @GetMapping("/distribution/priority")
    public ResponseEntity<Map<String, Integer>> getTaskDistributionByPriority() {
        Map<String, Integer> distribution = taskService.getTaskDistributionByPriority();
        return ResponseEntity.ok(distribution);
    }
    
    /**
     * Get recent tasks
     */
    @GetMapping("/recent")
    public ResponseEntity<List<EnhancedTaskDTO>> getRecentTasks(@RequestParam(defaultValue = "10") int limit) {
        List<EnhancedTaskDTO> tasks = taskService.getRecentTasks(limit);
        return ResponseEntity.ok(tasks);
    }
}
