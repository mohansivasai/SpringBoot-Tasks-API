package com.example.demo.service.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.DashboardDTO;
import com.example.demo.dto.UserStatsDTO;
import com.example.demo.dto.ProjectStatsDTO;
import com.example.demo.dto.TaskStatsDTO;
import com.example.demo.dto.RecentActivityDTO;
import com.example.demo.dto.UpcomingDeadlineDTO;
import com.example.demo.dto.TeamMemberDTO;
import com.example.demo.model.Task;
import com.example.demo.model.Project;
import com.example.demo.model.User;
import com.example.demo.repository.IUserRepository;
import com.example.demo.repository.IProjectRepository;
import com.example.demo.repository.IEnhancedTaskRepository;
import com.example.demo.repository.IProjectMemberRepository;
import com.example.demo.service.IDashboardService;

/**
 * Service implementation for Dashboard operations.
 * 
 * @author Mohan Siva Sai T
 * @version 1.0
 * @since 2024
 */
@Service
@Transactional(readOnly = true)
public class DashboardServiceImpl implements IDashboardService {
    
    @Autowired
    private IUserRepository userRepository;
    
    @Autowired
    private IProjectRepository projectRepository;
    
    @Autowired
    private IEnhancedTaskRepository taskRepository;
    
    @Autowired
    private IProjectMemberRepository projectMemberRepository;
    
    @Override
    public DashboardDTO getUserDashboard(String userUuid) {
        DashboardDTO dashboard = new DashboardDTO();
        
        // Get user stats
        dashboard.setUserStats(getUserStats());
        
        // Get project stats
        dashboard.setProjectStats(getProjectStats());
        
        // Get task stats for user
        TaskStatsDTO taskStats = getTaskStatsForUser(userUuid);
        dashboard.setTaskStats(taskStats);
        
        // Get recent activities
        dashboard.setRecentActivities(getRecentActivities(userUuid));
        
        // Get upcoming deadlines for user
        dashboard.setUpcomingDeadlines(getUpcomingDeadlinesForUser(userUuid));
        
        // Get task distribution
        dashboard.setTaskStatusDistribution(getTaskDistributionByStatus());
        dashboard.setPriorityDistribution(getTaskDistributionByPriority());
        
        // Get team members for user's projects
        dashboard.setTeamMembers(getTeamMembersForUser(userUuid));
        
        return dashboard;
    }
    
    @Override
    public DashboardDTO getAdminDashboard() {
        DashboardDTO dashboard = new DashboardDTO();
        
        // Get comprehensive stats for admin
        dashboard.setUserStats(getUserStats());
        dashboard.setProjectStats(getProjectStats());
        dashboard.setTaskStats(getAllTaskStats());
        dashboard.setRecentActivities(getAllRecentActivities());
        dashboard.setUpcomingDeadlines(getAllUpcomingDeadlines());
        dashboard.setTaskStatusDistribution(getTaskDistributionByStatus());
        dashboard.setPriorityDistribution(getTaskDistributionByPriority());
        dashboard.setTeamMembers(getAllTeamMembers());
        
        return dashboard;
    }
    
    @Override
    public DashboardDTO getProjectDashboard(String projectUuid) {
        DashboardDTO dashboard = new DashboardDTO();
        
        // Get project-specific stats
        dashboard.setUserStats(getUserStats());
        dashboard.setProjectStats(getProjectStats());
        dashboard.setTaskStats(getTaskStatsForProject(projectUuid));
        dashboard.setRecentActivities(getRecentActivitiesForProject(projectUuid));
        dashboard.setUpcomingDeadlines(getUpcomingDeadlinesForProject(projectUuid));
        dashboard.setTaskStatusDistribution(getTaskDistributionByStatusForProject(projectUuid));
        dashboard.setPriorityDistribution(getTaskDistributionByPriorityForProject(projectUuid));
        dashboard.setTeamMembers(getTeamMembersForProject(projectUuid));
        
        return dashboard;
    }
    
    @Override
    public DashboardDTO getTeamDashboard(String teamLeadUuid) {
        DashboardDTO dashboard = new DashboardDTO();
        
        // Get team-specific stats
        dashboard.setUserStats(getUserStats());
        dashboard.setProjectStats(getProjectStats());
        dashboard.setTaskStats(getTaskStatsForTeam(teamLeadUuid));
        dashboard.setRecentActivities(getRecentActivitiesForTeam(teamLeadUuid));
        dashboard.setUpcomingDeadlines(getUpcomingDeadlinesForTeam(teamLeadUuid));
        dashboard.setTaskStatusDistribution(getTaskDistributionByStatusForTeam(teamLeadUuid));
        dashboard.setPriorityDistribution(getTaskDistributionByPriorityForTeam(teamLeadUuid));
        dashboard.setTeamMembers(getTeamMembersForTeam(teamLeadUuid));
        
        return dashboard;
    }
    
    private UserStatsDTO getUserStats() {
        UserStatsDTO stats = new UserStatsDTO();
        stats.setTotalUsers(userRepository.count());
        stats.setActiveUsers((long) userRepository.findActiveUsers().size());
        stats.setNewUsersThisMonth(getNewUsersThisMonth());
        stats.setUsersByRole(0L); // Implement based on role
        return stats;
    }
    
    private ProjectStatsDTO getProjectStats() {
        ProjectStatsDTO stats = new ProjectStatsDTO();
        stats.setTotalProjects(projectRepository.count());
        stats.setActiveProjects((long) projectRepository.findActiveProjects().size());
        stats.setCompletedProjects((long) projectRepository.findByStatus(Project.ProjectStatus.COMPLETED).size());
        stats.setOverdueProjects((long) projectRepository.findOverdueProjects().size());
        return stats;
    }
    
    private TaskStatsDTO getTaskStatsForUser(String userUuid) {
        TaskStatsDTO stats = new TaskStatsDTO();
        stats.setTotalTasks(taskRepository.count());
        stats.setMyTasks(taskRepository.countByAssigneeUuid(userUuid));
        stats.setCompletedTasks((long) taskRepository.findByAssigneeUuidAndStatus(userUuid, Task.TaskStatus.DONE).size());
        stats.setOverdueTasks(taskRepository.findOverdueTasks().stream()
            .filter(task -> task.getAssignee() != null && task.getAssignee().getUuid().equals(userUuid))
            .count());
        stats.setTasksThisWeek(getTasksThisWeek(userUuid));
        stats.setAverageCompletionTime(getAverageCompletionTime(userUuid));
        return stats;
    }
    
    private TaskStatsDTO getTaskStatsForProject(String projectUuid) {
        TaskStatsDTO stats = new TaskStatsDTO();
        stats.setTotalTasks(taskRepository.countByProjectUuid(projectUuid));
        stats.setMyTasks(0L); // Not applicable for project dashboard
        stats.setCompletedTasks((long) taskRepository.findByProjectUuidAndStatus(projectUuid, Task.TaskStatus.DONE).size());
        stats.setOverdueTasks(taskRepository.findOverdueTasks().stream()
            .filter(task -> task.getProject().getUuid().equals(projectUuid))
            .count());
        stats.setTasksThisWeek(getTasksThisWeekForProject(projectUuid));
        stats.setAverageCompletionTime(getAverageCompletionTimeForProject(projectUuid));
        return stats;
    }
    
    private TaskStatsDTO getTaskStatsForTeam(String teamLeadUuid) {
        TaskStatsDTO stats = new TaskStatsDTO();
        // Get projects where user is team lead
        List<Project> teamProjects = projectMemberRepository.findProjectsByUserRole(teamLeadUuid, 
            com.example.demo.model.ProjectMember.ProjectRole.TEAM_LEAD);
        
        long totalTasks = teamProjects.stream()
            .mapToLong(project -> taskRepository.countByProjectUuid(project.getUuid()))
            .sum();
        
        stats.setTotalTasks(totalTasks);
        stats.setMyTasks(0L);
        stats.setCompletedTasks(0L); // Implement based on team projects
        stats.setOverdueTasks(0L); // Implement based on team projects
        stats.setTasksThisWeek(0L);
        stats.setAverageCompletionTime(0.0);
        return stats;
    }
    
    private TaskStatsDTO getAllTaskStats() {
        TaskStatsDTO stats = new TaskStatsDTO();
        stats.setTotalTasks(taskRepository.count());
        stats.setMyTasks(0L);
        stats.setCompletedTasks(taskRepository.countByStatus(Task.TaskStatus.DONE));
        stats.setOverdueTasks((long) taskRepository.findOverdueTasks().size());
        stats.setTasksThisWeek(0L);
        stats.setAverageCompletionTime(0.0);
        return stats;
    }
    
    private List<RecentActivityDTO> getRecentActivities(String userUuid) {
        List<RecentActivityDTO> activities = new ArrayList<>();
        
        // Get recent tasks created by user
        List<Task> recentTasks = taskRepository.findByReporterUuid(userUuid).stream()
            .filter(task -> task.getCreatedAt().isAfter(LocalDateTime.now().minusDays(7)))
            .toList();
        
        for (Task task : recentTasks) {
            RecentActivityDTO activity = new RecentActivityDTO();
            activity.setType("TASK_CREATED");
            activity.setDescription("Created task '" + task.getTitle() + "'");
            activity.setUser(task.getReporter().getFirstName() + " " + task.getReporter().getLastName());
            activity.setTimestamp(task.getCreatedAt().toString());
            activity.setProjectName(task.getProject().getName());
            activities.add(activity);
        }
        
        return activities;
    }
    
    private List<RecentActivityDTO> getRecentActivitiesForProject(String projectUuid) {
        List<RecentActivityDTO> activities = new ArrayList<>();
        
        // Get recent tasks in project
        List<Task> recentTasks = taskRepository.findByProjectUuid(projectUuid).stream()
            .filter(task -> task.getCreatedAt().isAfter(LocalDateTime.now().minusDays(7)))
            .toList();
        
        for (Task task : recentTasks) {
            RecentActivityDTO activity = new RecentActivityDTO();
            activity.setType("TASK_CREATED");
            activity.setDescription("Created task '" + task.getTitle() + "'");
            activity.setUser(task.getReporter().getFirstName() + " " + task.getReporter().getLastName());
            activity.setTimestamp(task.getCreatedAt().toString());
            activity.setProjectName(task.getProject().getName());
            activities.add(activity);
        }
        
        return activities;
    }
    
    private List<RecentActivityDTO> getRecentActivitiesForTeam(String teamLeadUuid) {
        // Similar to project activities but for team projects
        return new ArrayList<>();
    }
    
    private List<RecentActivityDTO> getAllRecentActivities() {
        List<RecentActivityDTO> activities = new ArrayList<>();
        
        // Get all recent tasks
        List<Task> recentTasks = taskRepository.findRecentTasks(LocalDateTime.now().minusDays(7));
        
        for (Task task : recentTasks) {
            RecentActivityDTO activity = new RecentActivityDTO();
            activity.setType("TASK_CREATED");
            activity.setDescription("Created task '" + task.getTitle() + "'");
            activity.setUser(task.getReporter().getFirstName() + " " + task.getReporter().getLastName());
            activity.setTimestamp(task.getCreatedAt().toString());
            activity.setProjectName(task.getProject().getName());
            activities.add(activity);
        }
        
        return activities;
    }
    
    private List<UpcomingDeadlineDTO> getUpcomingDeadlinesForUser(String userUuid) {
        List<UpcomingDeadlineDTO> deadlines = new ArrayList<>();
        
        List<Task> upcomingTasks = taskRepository.findTasksDueSoon(LocalDateTime.now().plusDays(7)).stream()
            .filter(task -> task.getAssignee() != null && task.getAssignee().getUuid().equals(userUuid))
            .toList();
        
        for (Task task : upcomingTasks) {
            UpcomingDeadlineDTO deadline = new UpcomingDeadlineDTO();
            deadline.setTaskKey(task.getTaskKey());
            deadline.setTitle(task.getTitle());
            deadline.setProjectName(task.getProject().getName());
            deadline.setDueDate(task.getDueDate().toString());
            deadline.setPriority(task.getPriority().name());
            deadlines.add(deadline);
        }
        
        return deadlines;
    }
    
    private List<UpcomingDeadlineDTO> getUpcomingDeadlinesForProject(String projectUuid) {
        List<UpcomingDeadlineDTO> deadlines = new ArrayList<>();
        
        List<Task> upcomingTasks = taskRepository.findTasksDueSoon(LocalDateTime.now().plusDays(7)).stream()
            .filter(task -> task.getProject().getUuid().equals(projectUuid))
            .toList();
        
        for (Task task : upcomingTasks) {
            UpcomingDeadlineDTO deadline = new UpcomingDeadlineDTO();
            deadline.setTaskKey(task.getTaskKey());
            deadline.setTitle(task.getTitle());
            deadline.setProjectName(task.getProject().getName());
            deadline.setDueDate(task.getDueDate().toString());
            deadline.setPriority(task.getPriority().name());
            deadlines.add(deadline);
        }
        
        return deadlines;
    }
    
    private List<UpcomingDeadlineDTO> getUpcomingDeadlinesForTeam(String teamLeadUuid) {
        // Similar to project deadlines but for team projects
        return new ArrayList<>();
    }
    
    private List<UpcomingDeadlineDTO> getAllUpcomingDeadlines() {
        List<UpcomingDeadlineDTO> deadlines = new ArrayList<>();
        
        List<Task> upcomingTasks = taskRepository.findTasksDueSoon(LocalDateTime.now().plusDays(7));
        
        for (Task task : upcomingTasks) {
            UpcomingDeadlineDTO deadline = new UpcomingDeadlineDTO();
            deadline.setTaskKey(task.getTaskKey());
            deadline.setTitle(task.getTitle());
            deadline.setProjectName(task.getProject().getName());
            deadline.setDueDate(task.getDueDate().toString());
            deadline.setPriority(task.getPriority().name());
            deadlines.add(deadline);
        }
        
        return deadlines;
    }
    
    private Map<String, Integer> getTaskDistributionByStatus() {
        Map<String, Integer> distribution = new HashMap<>();
        for (Task.TaskStatus status : Task.TaskStatus.values()) {
            distribution.put(status.name(), (int) taskRepository.countByStatus(status));
        }
        return distribution;
    }
    
    private Map<String, Integer> getTaskDistributionByStatusForProject(String projectUuid) {
        Map<String, Integer> distribution = new HashMap<>();
        for (Task.TaskStatus status : Task.TaskStatus.values()) {
            distribution.put(status.name(), taskRepository.findByProjectUuidAndStatus(projectUuid, status).size());
        }
        return distribution;
    }
    
    private Map<String, Integer> getTaskDistributionByStatusForTeam(String teamLeadUuid) {
        // Similar to project distribution but for team projects
        return new HashMap<>();
    }
    
    private Map<String, Integer> getTaskDistributionByPriority() {
        Map<String, Integer> distribution = new HashMap<>();
        for (Task.TaskPriority priority : Task.TaskPriority.values()) {
            distribution.put(priority.name(), (int) taskRepository.countByPriority(priority));
        }
        return distribution;
    }
    
    private Map<String, Integer> getTaskDistributionByPriorityForProject(String projectUuid) {
        Map<String, Integer> distribution = new HashMap<>();
        for (Task.TaskPriority priority : Task.TaskPriority.values()) {
            distribution.put(priority.name(), taskRepository.findByProjectUuid(projectUuid).stream()
                .filter(task -> task.getPriority() == priority)
                .toList().size());
        }
        return distribution;
    }
    
    private Map<String, Integer> getTaskDistributionByPriorityForTeam(String teamLeadUuid) {
        // Similar to project distribution but for team projects
        return new HashMap<>();
    }
    
    private List<TeamMemberDTO> getTeamMembersForUser(String userUuid) {
        List<TeamMemberDTO> members = new ArrayList<>();
        
        // Get projects where user is a member
        List<Project> userProjects = projectRepository.findProjectsByMemberUuid(userUuid);
        
        for (Project project : userProjects) {
            List<com.example.demo.model.ProjectMember> projectMembers = 
                projectMemberRepository.findActiveMembersByProjectUuid(project.getUuid());
            
            for (com.example.demo.model.ProjectMember member : projectMembers) {
                TeamMemberDTO teamMember = new TeamMemberDTO();
                teamMember.setUuid(member.getUser().getUuid());
                teamMember.setName(member.getUser().getFirstName() + " " + member.getUser().getLastName());
                teamMember.setRole(member.getRole().name());
                teamMember.setTaskCount(taskRepository.countByAssigneeUuid(member.getUser().getUuid()));
                teamMember.setStatus(member.getUser().getStatus().name());
                members.add(teamMember);
            }
        }
        
        return members;
    }
    
    private List<TeamMemberDTO> getTeamMembersForProject(String projectUuid) {
        List<TeamMemberDTO> members = new ArrayList<>();
        
        List<com.example.demo.model.ProjectMember> projectMembers = 
            projectMemberRepository.findActiveMembersByProjectUuid(projectUuid);
        
        for (com.example.demo.model.ProjectMember member : projectMembers) {
            TeamMemberDTO teamMember = new TeamMemberDTO();
            teamMember.setUuid(member.getUser().getUuid());
            teamMember.setName(member.getUser().getFirstName() + " " + member.getUser().getLastName());
            teamMember.setRole(member.getRole().name());
            teamMember.setTaskCount(taskRepository.countByAssigneeUuid(member.getUser().getUuid()));
            teamMember.setStatus(member.getUser().getStatus().name());
            members.add(teamMember);
        }
        
        return members;
    }
    
    private List<TeamMemberDTO> getTeamMembersForTeam(String teamLeadUuid) {
        // Similar to project members but for team projects
        return new ArrayList<>();
    }
    
    private List<TeamMemberDTO> getAllTeamMembers() {
        List<TeamMemberDTO> members = new ArrayList<>();
        
        List<User> allUsers = userRepository.findAll();
        for (User user : allUsers) {
            TeamMemberDTO teamMember = new TeamMemberDTO();
            teamMember.setUuid(user.getUuid());
            teamMember.setName(user.getFirstName() + " " + user.getLastName());
            teamMember.setRole(user.getRole().name());
            teamMember.setTaskCount(taskRepository.countByAssigneeUuid(user.getUuid()));
            teamMember.setStatus(user.getStatus().name());
            members.add(teamMember);
        }
        
        return members;
    }
    
    // Helper methods
    private long getNewUsersThisMonth() {
        LocalDateTime startOfMonth = LocalDateTime.now().withDayOfMonth(1).withHour(0).withMinute(0).withSecond(0);
        return userRepository.findAll().stream()
            .filter(user -> user.getCreatedAt().isAfter(startOfMonth))
            .count();
    }
    
    private long getTasksThisWeek(String userUuid) {
        LocalDateTime startOfWeek = LocalDateTime.now().minusDays(7);
        return taskRepository.findByAssigneeUuid(userUuid).stream()
            .filter(task -> task.getCreatedAt().isAfter(startOfWeek))
            .count();
    }
    
    private long getTasksThisWeekForProject(String projectUuid) {
        LocalDateTime startOfWeek = LocalDateTime.now().minusDays(7);
        return taskRepository.findByProjectUuid(projectUuid).stream()
            .filter(task -> task.getCreatedAt().isAfter(startOfWeek))
            .count();
    }
    
    private double getAverageCompletionTime(String userUuid) {
        // Implement calculation based on task completion times
        return 0.0;
    }
    
    private double getAverageCompletionTimeForProject(String projectUuid) {
        // Implement calculation based on project task completion times
        return 0.0;
    }
}
