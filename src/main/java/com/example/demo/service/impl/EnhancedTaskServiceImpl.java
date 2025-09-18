package com.example.demo.service.impl;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.EnhancedTaskDTO;
import com.example.demo.dto.TaskCommentDTO;
import com.example.demo.dto.TaskAttachmentDTO;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Project;
import com.example.demo.model.Task;
import com.example.demo.model.TaskComment;
import com.example.demo.model.TaskAttachment;
import com.example.demo.model.User;
import com.example.demo.repository.IEnhancedTaskRepository;
import com.example.demo.repository.ITaskCommentRepository;
import com.example.demo.repository.ITaskAttachmentRepository;
import com.example.demo.repository.IProjectRepository;
import com.example.demo.repository.IUserRepository;
import com.example.demo.service.IEnhancedTaskService;

/**
 * Service implementation for enhanced Task management operations.
 * 
 * @author Mohan Siva Sai T
 * @version 1.0
 * @since 2024
 */
@Service
@Transactional
public class EnhancedTaskServiceImpl implements IEnhancedTaskService {
    
    @Autowired
    private IEnhancedTaskRepository taskRepository;
    
    @Autowired
    private ITaskCommentRepository commentRepository;
    
    @Autowired
    private ITaskAttachmentRepository attachmentRepository;
    
    @Autowired
    private IProjectRepository projectRepository;
    
    @Autowired
    private IUserRepository userRepository;
    
    @Override
    public EnhancedTaskDTO createTask(EnhancedTaskDTO taskDTO, String reporterUuid) {
        User reporter = userRepository.findByUuid(reporterUuid)
            .orElseThrow(() -> new ResourceNotFoundException("Reporter not found with UUID: " + reporterUuid));
        
        Project project = projectRepository.findByUuid(taskDTO.getProjectUuid())
            .orElseThrow(() -> new ResourceNotFoundException("Project not found with UUID: " + taskDTO.getProjectUuid()));
        
        // Generate task key
        String taskKey = generateTaskKey(project.getProjectKey());
        
        Task task = new Task();
        task.setTaskKey(taskKey);
        task.setTitle(taskDTO.getTitle());
        task.setDescription(taskDTO.getDescription());
        task.setStatus(Task.TaskStatus.valueOf(taskDTO.getStatus()));
        task.setPriority(Task.TaskPriority.valueOf(taskDTO.getPriority()));
        task.setType(Task.TaskType.valueOf(taskDTO.getType()));
        task.setProject(project);
        task.setReporter(reporter);
        task.setStoryPoints(taskDTO.getStoryPoints());
        task.setEstimatedHours(taskDTO.getEstimatedHours());
        task.setDueDate(taskDTO.getDueDate());
        
        // Set assignee if provided
        if (taskDTO.getAssigneeUuid() != null) {
            User assignee = userRepository.findByUuid(taskDTO.getAssigneeUuid())
                .orElseThrow(() -> new ResourceNotFoundException("Assignee not found with UUID: " + taskDTO.getAssigneeUuid()));
            task.setAssignee(assignee);
        }
        
        Task savedTask = taskRepository.save(task);
        return convertToDTO(savedTask);
    }
    
    @Override
    @Transactional(readOnly = true)
    public EnhancedTaskDTO getTaskByUuid(String uuid) {
        Task task = taskRepository.findByUuid(uuid)
            .orElseThrow(() -> new ResourceNotFoundException("Task not found with UUID: " + uuid));
        return convertToDTO(task);
    }
    
    @Override
    @Transactional(readOnly = true)
    public EnhancedTaskDTO getTaskByKey(String taskKey) {
        Task task = taskRepository.findByTaskKey(taskKey)
            .orElseThrow(() -> new ResourceNotFoundException("Task not found with key: " + taskKey));
        return convertToDTO(task);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<EnhancedTaskDTO> getAllTasks() {
        return taskRepository.findAll().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<EnhancedTaskDTO> getTasksByProject(String projectUuid) {
        return taskRepository.findByProjectUuid(projectUuid).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<EnhancedTaskDTO> getTasksByAssignee(String assigneeUuid) {
        return taskRepository.findByAssigneeUuid(assigneeUuid).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<EnhancedTaskDTO> getTasksByReporter(String reporterUuid) {
        return taskRepository.findByReporterUuid(reporterUuid).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<EnhancedTaskDTO> getTasksByStatus(String status) {
        return taskRepository.findByStatus(Task.TaskStatus.valueOf(status)).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<EnhancedTaskDTO> getTasksByPriority(String priority) {
        return taskRepository.findByPriority(Task.TaskPriority.valueOf(priority)).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<EnhancedTaskDTO> getTasksByType(String type) {
        return taskRepository.findByType(Task.TaskType.valueOf(type)).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<EnhancedTaskDTO> getTasksByProjectAndStatus(String projectUuid, String status) {
        return taskRepository.findByProjectUuidAndStatus(projectUuid, Task.TaskStatus.valueOf(status)).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<EnhancedTaskDTO> getTasksByAssigneeAndStatus(String assigneeUuid, String status) {
        return taskRepository.findByAssigneeUuidAndStatus(assigneeUuid, Task.TaskStatus.valueOf(status)).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<EnhancedTaskDTO> getOverdueTasks() {
        return taskRepository.findOverdueTasks().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<EnhancedTaskDTO> getTasksDueSoon(int days) {
        LocalDateTime endDate = LocalDateTime.now().plusDays(days);
        return taskRepository.findTasksDueSoon(endDate).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<EnhancedTaskDTO> getUnassignedTasks() {
        return taskRepository.findUnassignedTasks().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<EnhancedTaskDTO> getHighPriorityTasks() {
        return taskRepository.findHighPriorityTasks().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<EnhancedTaskDTO> searchTasksByTitle(String title) {
        return taskRepository.findByTitleContaining(title).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public EnhancedTaskDTO updateTask(String uuid, EnhancedTaskDTO taskDTO) {
        Task task = taskRepository.findByUuid(uuid)
            .orElseThrow(() -> new ResourceNotFoundException("Task not found with UUID: " + uuid));
        
        task.setTitle(taskDTO.getTitle());
        task.setDescription(taskDTO.getDescription());
        task.setStatus(Task.TaskStatus.valueOf(taskDTO.getStatus()));
        task.setPriority(Task.TaskPriority.valueOf(taskDTO.getPriority()));
        task.setType(Task.TaskType.valueOf(taskDTO.getType()));
        task.setStoryPoints(taskDTO.getStoryPoints());
        task.setEstimatedHours(taskDTO.getEstimatedHours());
        task.setActualHours(taskDTO.getActualHours());
        task.setDueDate(taskDTO.getDueDate());
        
        // Update assignee if provided
        if (taskDTO.getAssigneeUuid() != null) {
            User assignee = userRepository.findByUuid(taskDTO.getAssigneeUuid())
                .orElseThrow(() -> new ResourceNotFoundException("Assignee not found with UUID: " + taskDTO.getAssigneeUuid()));
            task.setAssignee(assignee);
        }
        
        Task savedTask = taskRepository.save(task);
        return convertToDTO(savedTask);
    }
    
    @Override
    public EnhancedTaskDTO updateTaskStatus(String uuid, String status) {
        Task task = taskRepository.findByUuid(uuid)
            .orElseThrow(() -> new ResourceNotFoundException("Task not found with UUID: " + uuid));
        
        task.setStatus(Task.TaskStatus.valueOf(status));
        Task savedTask = taskRepository.save(task);
        return convertToDTO(savedTask);
    }
    
    @Override
    public EnhancedTaskDTO updateTaskPriority(String uuid, String priority) {
        Task task = taskRepository.findByUuid(uuid)
            .orElseThrow(() -> new ResourceNotFoundException("Task not found with UUID: " + uuid));
        
        task.setPriority(Task.TaskPriority.valueOf(priority));
        Task savedTask = taskRepository.save(task);
        return convertToDTO(savedTask);
    }
    
    @Override
    public EnhancedTaskDTO assignTask(String uuid, String assigneeUuid) {
        Task task = taskRepository.findByUuid(uuid)
            .orElseThrow(() -> new ResourceNotFoundException("Task not found with UUID: " + uuid));
        
        User assignee = userRepository.findByUuid(assigneeUuid)
            .orElseThrow(() -> new ResourceNotFoundException("Assignee not found with UUID: " + assigneeUuid));
        
        task.setAssignee(assignee);
        Task savedTask = taskRepository.save(task);
        return convertToDTO(savedTask);
    }
    
    @Override
    public EnhancedTaskDTO unassignTask(String uuid) {
        Task task = taskRepository.findByUuid(uuid)
            .orElseThrow(() -> new ResourceNotFoundException("Task not found with UUID: " + uuid));
        
        task.setAssignee(null);
        Task savedTask = taskRepository.save(task);
        return convertToDTO(savedTask);
    }
    
    @Override
    public EnhancedTaskDTO updateTimeTracking(String uuid, Double estimatedHours, Double actualHours) {
        Task task = taskRepository.findByUuid(uuid)
            .orElseThrow(() -> new ResourceNotFoundException("Task not found with UUID: " + uuid));
        
        task.setEstimatedHours(estimatedHours);
        task.setActualHours(actualHours);
        Task savedTask = taskRepository.save(task);
        return convertToDTO(savedTask);
    }
    
    @Override
    public void deleteTask(String uuid) {
        Task task = taskRepository.findByUuid(uuid)
            .orElseThrow(() -> new ResourceNotFoundException("Task not found with UUID: " + uuid));
        
        taskRepository.delete(task);
    }
    
    @Override
    public TaskCommentDTO addComment(String taskUuid, String userUuid, String content) {
        Task task = taskRepository.findByUuid(taskUuid)
            .orElseThrow(() -> new ResourceNotFoundException("Task not found with UUID: " + taskUuid));
        
        User user = userRepository.findByUuid(userUuid)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with UUID: " + userUuid));
        
        TaskComment comment = new TaskComment();
        comment.setTask(task);
        comment.setUser(user);
        comment.setContent(content);
        
        TaskComment savedComment = commentRepository.save(comment);
        return convertCommentToDTO(savedComment);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<TaskCommentDTO> getTaskComments(String taskUuid) {
        return commentRepository.findByTaskUuid(taskUuid).stream()
            .map(this::convertCommentToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public TaskCommentDTO updateComment(Long commentId, String content) {
        TaskComment comment = commentRepository.findById(commentId)
            .orElseThrow(() -> new ResourceNotFoundException("Comment not found with ID: " + commentId));
        
        comment.setContent(content);
        TaskComment savedComment = commentRepository.save(comment);
        return convertCommentToDTO(savedComment);
    }
    
    @Override
    public void deleteComment(Long commentId) {
        TaskComment comment = commentRepository.findById(commentId)
            .orElseThrow(() -> new ResourceNotFoundException("Comment not found with ID: " + commentId));
        
        commentRepository.delete(comment);
    }
    
    @Override
    public TaskAttachmentDTO uploadAttachment(String taskUuid, String userUuid, String fileName, 
                                            String filePath, Long fileSize, String contentType) {
        Task task = taskRepository.findByUuid(taskUuid)
            .orElseThrow(() -> new ResourceNotFoundException("Task not found with UUID: " + taskUuid));
        
        User user = userRepository.findByUuid(userUuid)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with UUID: " + userUuid));
        
        TaskAttachment attachment = new TaskAttachment();
        attachment.setTask(task);
        attachment.setUploadedBy(user);
        attachment.setFileName(fileName);
        attachment.setFilePath(filePath);
        attachment.setFileSize(fileSize);
        attachment.setContentType(contentType);
        
        TaskAttachment savedAttachment = attachmentRepository.save(attachment);
        return convertAttachmentToDTO(savedAttachment);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<TaskAttachmentDTO> getTaskAttachments(String taskUuid) {
        return attachmentRepository.findByTaskUuid(taskUuid).stream()
            .map(this::convertAttachmentToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public void deleteAttachment(Long attachmentId) {
        TaskAttachment attachment = attachmentRepository.findById(attachmentId)
            .orElseThrow(() -> new ResourceNotFoundException("Attachment not found with ID: " + attachmentId));
        
        attachmentRepository.delete(attachment);
    }
    
    @Override
    @Transactional(readOnly = true)
    public TaskStatsDTO getTaskStats() {
        TaskStatsDTO stats = new TaskStatsDTO();
        stats.setTotalTasks(taskRepository.count());
        stats.setCompletedTasks(taskRepository.countByStatus(Task.TaskStatus.DONE));
        stats.setOverdueTasks(taskRepository.findOverdueTasks().size());
        stats.setTasksThisWeek(0); // Implement based on created date
        stats.setAverageCompletionTime(0.0); // Implement calculation
        return stats;
    }
    
    @Override
    @Transactional(readOnly = true)
    public TaskStatsDTO getTaskStatsByProject(String projectUuid) {
        TaskStatsDTO stats = new TaskStatsDTO();
        stats.setTotalTasks(taskRepository.countByProjectUuid(projectUuid));
        stats.setCompletedTasks(0); // Implement based on project and status
        stats.setOverdueTasks(0); // Implement based on project and overdue
        return stats;
    }
    
    @Override
    @Transactional(readOnly = true)
    public TaskStatsDTO getTaskStatsByAssignee(String assigneeUuid) {
        TaskStatsDTO stats = new TaskStatsDTO();
        stats.setTotalTasks(taskRepository.countByAssigneeUuid(assigneeUuid));
        stats.setMyTasks(taskRepository.countByAssigneeUuid(assigneeUuid));
        stats.setCompletedTasks(0); // Implement based on assignee and status
        stats.setOverdueTasks(0); // Implement based on assignee and overdue
        return stats;
    }
    
    @Override
    @Transactional(readOnly = true)
    public Map<String, Integer> getTaskDistributionByStatus() {
        Map<String, Integer> distribution = new HashMap<>();
        for (Task.TaskStatus status : Task.TaskStatus.values()) {
            distribution.put(status.name(), (int) taskRepository.countByStatus(status));
        }
        return distribution;
    }
    
    @Override
    @Transactional(readOnly = true)
    public Map<String, Integer> getTaskDistributionByPriority() {
        Map<String, Integer> distribution = new HashMap<>();
        for (Task.TaskPriority priority : Task.TaskPriority.values()) {
            distribution.put(priority.name(), (int) taskRepository.countByPriority(priority));
        }
        return distribution;
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<EnhancedTaskDTO> getRecentTasks(int limit) {
        LocalDateTime since = LocalDateTime.now().minusDays(7);
        return taskRepository.findRecentTasks(since).stream()
            .limit(limit)
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    private String generateTaskKey(String projectKey) {
        // Get the next task number for this project
        long taskCount = taskRepository.countByProjectUuid(projectRepository.findByProjectKey(projectKey).get().getUuid());
        return projectKey + "-" + String.format("%03d", taskCount + 1);
    }
    
    private EnhancedTaskDTO convertToDTO(Task task) {
        EnhancedTaskDTO dto = new EnhancedTaskDTO();
        dto.setUuid(task.getUuid());
        dto.setTaskKey(task.getTaskKey());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setStatus(task.getStatus().name());
        dto.setPriority(task.getPriority().name());
        dto.setType(task.getType().name());
        dto.setProjectUuid(task.getProject().getUuid());
        dto.setProjectName(task.getProject().getName());
        dto.setReporterUuid(task.getReporter().getUuid());
        dto.setReporterName(task.getReporter().getFirstName() + " " + task.getReporter().getLastName());
        dto.setStoryPoints(task.getStoryPoints());
        dto.setEstimatedHours(task.getEstimatedHours());
        dto.setActualHours(task.getActualHours());
        dto.setDueDate(task.getDueDate());
        dto.setCreatedAt(task.getCreatedAt());
        dto.setUpdatedAt(task.getUpdatedAt());
        dto.setResolvedAt(task.getResolvedAt());
        
        if (task.getAssignee() != null) {
            dto.setAssigneeUuid(task.getAssignee().getUuid());
            dto.setAssigneeName(task.getAssignee().getFirstName() + " " + task.getAssignee().getLastName());
        }
        
        return dto;
    }
    
    private TaskCommentDTO convertCommentToDTO(TaskComment comment) {
        TaskCommentDTO dto = new TaskCommentDTO();
        dto.setId(comment.getId());
        dto.setTaskUuid(comment.getTask().getUuid());
        dto.setUserUuid(comment.getUser().getUuid());
        dto.setUserName(comment.getUser().getFirstName() + " " + comment.getUser().getLastName());
        dto.setContent(comment.getContent());
        dto.setCreatedAt(comment.getCreatedAt());
        dto.setUpdatedAt(comment.getUpdatedAt());
        return dto;
    }
    
    private TaskAttachmentDTO convertAttachmentToDTO(TaskAttachment attachment) {
        TaskAttachmentDTO dto = new TaskAttachmentDTO();
        dto.setId(attachment.getId());
        dto.setTaskUuid(attachment.getTask().getUuid());
        dto.setUploadedByUuid(attachment.getUploadedBy().getUuid());
        dto.setUploadedByName(attachment.getUploadedBy().getFirstName() + " " + attachment.getUploadedBy().getLastName());
        dto.setFileName(attachment.getFileName());
        dto.setFilePath(attachment.getFilePath());
        dto.setFileSize(attachment.getFileSize());
        dto.setContentType(attachment.getContentType());
        dto.setUploadedAt(attachment.getUploadedAt());
        return dto;
    }
}
