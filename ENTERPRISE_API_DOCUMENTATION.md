# 🏢 Enterprise Task Management API Documentation

## Overview

This is a comprehensive REST API for an enterprise-grade task management system similar to JIRA. The API provides full CRUD operations for users, projects, tasks, and collaboration features.

## Base Information

- **Base URL**: `http://localhost:4040/api`
- **Content-Type**: `application/json`
- **Authentication**: JWT Bearer Token
- **API Version**: v1

## Authentication

All endpoints (except login/register) require JWT authentication. Include the token in the Authorization header:

```
Authorization: Bearer <your-jwt-token>
```

## API Endpoints

### 🔐 Authentication Endpoints

#### Login
```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "admin123"
}
```

**Response:**
```json
{
  "accessToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "refreshToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "tokenType": "Bearer",
  "expiresIn": 86400000,
  "user": {
    "uuid": "550e8400-e29b-41d4-a716-446655440000",
    "email": "admin@enterprise.com",
    "username": "admin",
    "firstName": "System",
    "lastName": "Administrator",
    "role": "ADMIN",
    "status": "ACTIVE"
  }
}
```

#### Register
```http
POST /api/auth/register
Content-Type: application/json

{
  "email": "user@example.com",
  "username": "johndoe",
  "password": "password123",
  "firstName": "John",
  "lastName": "Doe",
  "department": "Engineering",
  "role": "DEVELOPER",
  "status": "ACTIVE"
}
```

### 👥 User Management Endpoints

#### Get All Users
```http
GET /api/users
Authorization: Bearer <token>
```

#### Get User by UUID
```http
GET /api/users/{uuid}
Authorization: Bearer <token>
```

#### Create User
```http
POST /api/users
Authorization: Bearer <token>
Content-Type: application/json

{
  "email": "newuser@example.com",
  "username": "newuser",
  "password": "password123",
  "firstName": "New",
  "lastName": "User",
  "department": "Engineering",
  "role": "DEVELOPER",
  "status": "ACTIVE"
}
```

#### Update User
```http
PUT /api/users/{uuid}
Authorization: Bearer <token>
Content-Type: application/json

{
  "firstName": "Updated",
  "lastName": "Name",
  "department": "Marketing"
}
```

#### Get Users by Role
```http
GET /api/users/role/{role}
Authorization: Bearer <token>
```

**Available Roles:** `ADMIN`, `PROJECT_MANAGER`, `DEVELOPER`, `TESTER`, `VIEWER`

#### Get Users by Status
```http
GET /api/users/status/{status}
Authorization: Bearer <token>
```

**Available Statuses:** `ACTIVE`, `INACTIVE`, `SUSPENDED`, `PENDING_ACTIVATION`

#### Search Users by Name
```http
GET /api/users/search?name=john
Authorization: Bearer <token>
```

#### Get User Statistics
```http
GET /api/users/stats
Authorization: Bearer <token>
```

### 📋 Project Management Endpoints

#### Get All Projects
```http
GET /api/projects
Authorization: Bearer <token>
```

#### Create Project
```http
POST /api/projects?creatorUuid={creatorUuid}
Authorization: Bearer <token>
Content-Type: application/json

{
  "name": "New Project",
  "description": "Project description",
  "projectKey": "PROJ-001",
  "status": "PLANNING",
  "priority": "MEDIUM",
  "startDate": "2024-01-01T00:00:00",
  "endDate": "2024-12-31T23:59:59"
}
```

#### Get Project by UUID
```http
GET /api/projects/{uuid}
Authorization: Bearer <token>
```

#### Update Project
```http
PUT /api/projects/{uuid}
Authorization: Bearer <token>
Content-Type: application/json

{
  "name": "Updated Project Name",
  "description": "Updated description",
  "status": "ACTIVE",
  "priority": "HIGH"
}
```

#### Add Team Member
```http
POST /api/projects/{projectUuid}/members?userUuid={userUuid}&role={role}
Authorization: Bearer <token>
```

**Available Roles:** `PROJECT_MANAGER`, `TEAM_LEAD`, `DEVELOPER`, `TESTER`, `DESIGNER`, `ANALYST`, `VIEWER`

#### Get Project Members
```http
GET /api/projects/{projectUuid}/members
Authorization: Bearer <token>
```

#### Get Projects by Creator
```http
GET /api/projects/creator/{creatorUuid}
Authorization: Bearer <token>
```

#### Get Projects by Member
```http
GET /api/projects/member/{memberUuid}
Authorization: Bearer <token>
```

### 🎯 Task Management Endpoints

#### Get All Tasks
```http
GET /api/tasks
Authorization: Bearer <token>
```

#### Create Task
```http
POST /api/tasks?reporterUuid={reporterUuid}
Authorization: Bearer <token>
Content-Type: application/json

{
  "title": "Implement user authentication",
  "description": "Implement JWT-based authentication system",
  "status": "TODO",
  "priority": "HIGH",
  "type": "STORY",
  "projectUuid": "550e8400-e29b-41d4-a716-446655440000",
  "assigneeUuid": "550e8400-e29b-41d4-a716-446655440001",
  "storyPoints": 8,
  "estimatedHours": 16.0,
  "dueDate": "2024-02-15T17:00:00"
}
```

#### Get Task by UUID
```http
GET /api/tasks/{uuid}
Authorization: Bearer <token>
```

#### Update Task
```http
PUT /api/tasks/{uuid}
Authorization: Bearer <token>
Content-Type: application/json

{
  "title": "Updated task title",
  "description": "Updated description",
  "status": "IN_PROGRESS",
  "priority": "CRITICAL"
}
```

#### Assign Task
```http
PUT /api/tasks/{uuid}/assign?assigneeUuid={assigneeUuid}
Authorization: Bearer <token>
```

#### Update Task Status
```http
PUT /api/tasks/{uuid}/status?status={status}
Authorization: Bearer <token>
```

**Available Statuses:** `TODO`, `IN_PROGRESS`, `IN_REVIEW`, `TESTING`, `DONE`, `CANCELLED`, `BLOCKED`

#### Get Tasks by Project
```http
GET /api/tasks/project/{projectUuid}
Authorization: Bearer <token>
```

#### Get Tasks by Assignee
```http
GET /api/tasks/assignee/{assigneeUuid}
Authorization: Bearer <token>
```

#### Get Tasks by Status
```http
GET /api/tasks/status/{status}
Authorization: Bearer <token>
```

#### Get Overdue Tasks
```http
GET /api/tasks/overdue
Authorization: Bearer <token>
```

#### Get High Priority Tasks
```http
GET /api/tasks/high-priority
Authorization: Bearer <token>
```

#### Search Tasks by Title
```http
GET /api/tasks/search?title=authentication
Authorization: Bearer <token>
```

### 💬 Task Collaboration Endpoints

#### Add Comment
```http
POST /api/tasks/{taskUuid}/comments?userUuid={userUuid}&content={content}
Authorization: Bearer <token>
```

#### Get Task Comments
```http
GET /api/tasks/{taskUuid}/comments
Authorization: Bearer <token>
```

#### Update Comment
```http
PUT /api/tasks/comments/{commentId}?content={content}
Authorization: Bearer <token>
```

#### Delete Comment
```http
DELETE /api/tasks/comments/{commentId}
Authorization: Bearer <token>
```

#### Upload Attachment
```http
POST /api/tasks/{taskUuid}/attachments
Authorization: Bearer <token>
Content-Type: multipart/form-data

{
  "userUuid": "550e8400-e29b-41d4-a716-446655440000",
  "fileName": "document.pdf",
  "filePath": "/uploads/document.pdf",
  "fileSize": 1024000,
  "contentType": "application/pdf"
}
```

#### Get Task Attachments
```http
GET /api/tasks/{taskUuid}/attachments
Authorization: Bearer <token>
```

### 📊 Dashboard and Analytics Endpoints

#### Get User Dashboard
```http
GET /api/dashboard/user/{userUuid}
Authorization: Bearer <token>
```

**Response:**
```json
{
  "userStats": {
    "totalUsers": 150,
    "activeUsers": 120,
    "newUsersThisMonth": 15
  },
  "projectStats": {
    "totalProjects": 25,
    "activeProjects": 18,
    "completedProjects": 5,
    "overdueProjects": 2
  },
  "taskStats": {
    "totalTasks": 500,
    "myTasks": 25,
    "completedTasks": 300,
    "overdueTasks": 15,
    "tasksThisWeek": 10,
    "averageCompletionTime": 2.5
  },
  "recentActivities": [
    {
      "type": "TASK_CREATED",
      "description": "Created task 'Implement authentication'",
      "user": "John Doe",
      "timestamp": "2024-01-15T10:30:00",
      "projectName": "Enterprise System"
    }
  ],
  "upcomingDeadlines": [
    {
      "taskKey": "PROJ-001-001",
      "title": "Complete user management",
      "projectName": "Enterprise System",
      "dueDate": "2024-01-20T17:00:00",
      "priority": "HIGH"
    }
  ],
  "taskStatusDistribution": {
    "TODO": 50,
    "IN_PROGRESS": 30,
    "DONE": 200,
    "BLOCKED": 5
  },
  "priorityDistribution": {
    "LOW": 100,
    "MEDIUM": 200,
    "HIGH": 150,
    "CRITICAL": 50
  }
}
```

#### Get Admin Dashboard
```http
GET /api/dashboard/admin
Authorization: Bearer <token>
```

#### Get Project Dashboard
```http
GET /api/dashboard/project/{projectUuid}
Authorization: Bearer <token>
```

#### Get Task Statistics
```http
GET /api/tasks/stats
Authorization: Bearer <token>
```

#### Get Task Distribution by Status
```http
GET /api/tasks/distribution/status
Authorization: Bearer <token>
```

## Error Responses

All endpoints return standardized error responses:

```json
{
  "timestamp": "2024-01-15T10:30:00.000+00:00",
  "status": 404,
  "error": "Not Found",
  "message": "User not found with UUID: 550e8400-e29b-41d4-a716-446655440000",
  "path": "/api/users/550e8400-e29b-41d4-a716-446655440000"
}
```

## HTTP Status Codes

| Code | Description |
|------|-------------|
| 200 | OK - Request successful |
| 201 | Created - Resource created successfully |
| 204 | No Content - Request successful, no content returned |
| 400 | Bad Request - Invalid request data |
| 401 | Unauthorized - Authentication required |
| 403 | Forbidden - Insufficient permissions |
| 404 | Not Found - Resource not found |
| 409 | Conflict - Resource already exists |
| 500 | Internal Server Error - Server error |

## Rate Limiting

- **Rate Limit**: 1000 requests per hour per user
- **Headers**: `X-RateLimit-Limit`, `X-RateLimit-Remaining`, `X-RateLimit-Reset`

## Pagination

For list endpoints, use query parameters:

- `page` - Page number (default: 0)
- `size` - Page size (default: 20, max: 100)
- `sort` - Sort field (default: id)
- `direction` - Sort direction (ASC/DESC, default: ASC)

Example:
```http
GET /api/tasks?page=0&size=10&sort=createdAt&direction=DESC
```

## Filtering and Searching

Many endpoints support filtering:

```http
GET /api/tasks?status=IN_PROGRESS&priority=HIGH&assigneeUuid=550e8400-e29b-41d4-a716-446655440000
```

## WebSocket Support

Real-time updates are available via WebSocket:

```javascript
const ws = new WebSocket('ws://localhost:4040/api/ws');
ws.onmessage = function(event) {
    const update = JSON.parse(event.data);
    // Handle real-time updates
};
```

## SDKs and Libraries

Official SDKs available for:
- JavaScript/TypeScript
- Java
- Python
- C#

## Support

For API support:
- **Documentation**: `/api/swagger-ui`
- **Health Check**: `/api/actuator/health`
- **Metrics**: `/api/actuator/metrics`

---

**Ready to build amazing enterprise applications! 🚀**
