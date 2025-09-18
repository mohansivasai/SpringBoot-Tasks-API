# 🏢 Enterprise Task Management System

A comprehensive, JIRA-like enterprise task management application built with Spring Boot, featuring multi-user support, project management, role-based access control, and advanced collaboration features.

## 🌟 **Enterprise Features**

### **👥 User Management**
- **Multi-tenant Architecture**: Each user has their own workspace
- **Role-Based Access Control**: Admin, Project Manager, Developer, Tester, Viewer roles
- **User Profiles**: Complete user information with department and contact details
- **Authentication & Authorization**: JWT-based secure authentication

### **📋 Project Management**
- **Project Creation & Management**: Create and manage multiple projects
- **Team Collaboration**: Add team members with specific project roles
- **Project Status Tracking**: Planning, Active, On Hold, Completed, Cancelled
- **Priority Management**: Low, Medium, High, Critical priorities

### **🎯 Advanced Task Management**
- **Task Types**: Story, Bug, Task, Epic, Subtask
- **Status Workflow**: To Do → In Progress → In Review → Testing → Done
- **Priority Levels**: Lowest, Low, Medium, High, Highest, Critical
- **Time Tracking**: Estimated hours, actual hours, story points
- **Due Date Management**: Track deadlines and overdue tasks

### **💬 Collaboration Features**
- **Task Comments**: Team communication on specific tasks
- **File Attachments**: Share documents and resources
- **Activity Tracking**: Complete audit trail of all actions
- **Email Notifications**: Automated notifications for task updates

### **📊 Analytics & Reporting**
- **Dashboard**: Comprehensive overview of user and project statistics
- **Task Distribution**: Status and priority distribution charts
- **Team Performance**: Individual and team productivity metrics
- **Deadline Tracking**: Upcoming deadlines and overdue items

## 🏗️ **System Architecture**

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   Frontend      │    │   API Gateway   │    │   Microservices │
│   (React/Vue)   │◄──►│   (Spring Boot) │◄──►│   (Future)      │
└─────────────────┘    └─────────────────┘    └─────────────────┘
                                │
                                ▼
                       ┌─────────────────┐
                       │   Database      │
                       │   (MySQL)       │
                       └─────────────────┘
```

## 🚀 **Quick Start**

### **Prerequisites**
- Java 21+
- MySQL 8.0+
- Maven 3.6+

### **1. Database Setup**
```sql
CREATE DATABASE enterprise_taskdb;
```

### **2. Environment Configuration**
Create a `.env` file in the project root:
```env
# Database Configuration
DB_USERNAME=your_username
DB_PASSWORD=your_password

# JWT Configuration
JWT_SECRET=your_super_secret_jwt_key_here
JWT_EXPIRATION=86400000

# Email Configuration
SMTP_HOST=smtp.gmail.com
SMTP_PORT=587
SMTP_USERNAME=your_email@gmail.com
SMTP_PASSWORD=your_app_password

# Admin Configuration
ADMIN_USERNAME=admin
ADMIN_PASSWORD=secure_admin_password
```

### **3. Run the Application**
```bash
# Using Maven Wrapper
./mvnw spring-boot:run

# Or using Maven
mvn spring-boot:run
```

### **4. Access the Application**
- **API Base URL**: `http://localhost:4040/api`
- **Swagger UI**: `http://localhost:4040/api/swagger-ui`
- **Health Check**: `http://localhost:4040/api/actuator/health`

## 📚 **API Endpoints**

### **Authentication**
- `POST /api/auth/login` - User login
- `POST /api/auth/register` - User registration
- `POST /api/auth/refresh` - Refresh JWT token
- `POST /api/auth/logout` - User logout

### **User Management**
- `GET /api/users` - Get all users (Admin only)
- `GET /api/users/{uuid}` - Get user by UUID
- `PUT /api/users/{uuid}` - Update user
- `DELETE /api/users/{uuid}` - Delete user (Admin only)

### **Project Management**
- `POST /api/projects` - Create project
- `GET /api/projects` - Get user's projects
- `GET /api/projects/{uuid}` - Get project details
- `PUT /api/projects/{uuid}` - Update project
- `DELETE /api/projects/{uuid}` - Delete project
- `POST /api/projects/{uuid}/members` - Add team member
- `DELETE /api/projects/{uuid}/members/{userId}` - Remove team member

### **Task Management**
- `POST /api/tasks` - Create task
- `GET /api/tasks` - Get user's tasks
- `GET /api/tasks/project/{projectUuid}` - Get project tasks
- `GET /api/tasks/{uuid}` - Get task details
- `PUT /api/tasks/{uuid}` - Update task
- `DELETE /api/tasks/{uuid}` - Delete task
- `POST /api/tasks/{uuid}/comments` - Add comment
- `POST /api/tasks/{uuid}/attachments` - Upload attachment

### **Dashboard & Analytics**
- `GET /api/dashboard` - Get user dashboard
- `GET /api/analytics/tasks` - Task analytics
- `GET /api/analytics/projects` - Project analytics
- `GET /api/analytics/team` - Team performance

## 🔐 **Security Features**

### **Authentication**
- JWT-based authentication
- Password encryption with BCrypt
- Session management
- Token refresh mechanism

### **Authorization**
- Role-based access control (RBAC)
- Project-level permissions
- Task-level permissions
- API endpoint protection

### **Data Security**
- Environment variable configuration
- Database connection encryption
- File upload validation
- SQL injection prevention

## 📊 **Database Schema**

### **Core Tables**
- `users` - User information and authentication
- `projects` - Project management
- `project_members` - Project team members
- `tasks` - Task management
- `task_comments` - Task collaboration
- `task_attachments` - File attachments

### **Relationships**
- User → Projects (One-to-Many)
- Project → Tasks (One-to-Many)
- User → Tasks (Assignee/Reporter)
- Task → Comments (One-to-Many)
- Task → Attachments (One-to-Many)

## 🎨 **Frontend Integration**

### **React/Vue.js Components**
```javascript
// Example React component for task management
const TaskManagement = () => {
  const [tasks, setTasks] = useState([]);
  const [projects, setProjects] = useState([]);
  
  useEffect(() => {
    // Fetch user's tasks and projects
    fetchUserData();
  }, []);
  
  return (
    <div className="task-management">
      <ProjectSelector projects={projects} />
      <TaskList tasks={tasks} />
      <TaskCreator />
    </div>
  );
};
```

### **API Integration**
```javascript
// Example API service
const apiService = {
  async getTasks() {
    const response = await fetch('/api/tasks', {
      headers: {
        'Authorization': `Bearer ${getToken()}`,
        'Content-Type': 'application/json'
      }
    });
    return response.json();
  },
  
  async createTask(taskData) {
    const response = await fetch('/api/tasks', {
      method: 'POST',
      headers: {
        'Authorization': `Bearer ${getToken()}`,
        'Content-Type': 'application/json'
      },
      body: JSON.stringify(taskData)
    });
    return response.json();
  }
};
```

## 🚀 **Deployment**

### **Docker Deployment**
```dockerfile
FROM openjdk:21-jdk-slim
COPY target/enterprise-task-management-0.0.1-SNAPSHOT.war app.war
EXPOSE 4040
ENTRYPOINT ["java", "-jar", "/app.war"]
```

### **Production Configuration**
```yaml
# docker-compose.yml
version: '3.8'
services:
  app:
    build: .
    ports:
      - "4040:4040"
    environment:
      - DB_USERNAME=${DB_USERNAME}
      - DB_PASSWORD=${DB_PASSWORD}
      - JWT_SECRET=${JWT_SECRET}
    depends_on:
      - mysql
      
  mysql:
    image: mysql:8.0
    environment:
      - MYSQL_ROOT_PASSWORD=${MYSQL_ROOT_PASSWORD}
      - MYSQL_DATABASE=enterprise_taskdb
    volumes:
      - mysql_data:/var/lib/mysql
      
volumes:
  mysql_data:
```

## 📈 **Monitoring & Analytics**

### **Health Checks**
- Application health monitoring
- Database connection status
- Memory and CPU usage
- Custom business metrics

### **Logging**
- Structured logging with Logback
- Request/response logging
- Error tracking and alerting
- Performance monitoring

## 🔧 **Development**

### **Code Quality**
- SonarQube integration
- Unit and integration tests
- Code coverage reporting
- Static code analysis

### **CI/CD Pipeline**
```yaml
# GitHub Actions example
name: CI/CD Pipeline
on: [push, pull_request]
jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v2
      - name: Set up JDK 21
        uses: actions/setup-java@v2
        with:
          java-version: '21'
      - name: Run tests
        run: ./mvnw test
      - name: Build application
        run: ./mvnw package
```

## 🤝 **Contributing**

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new features
5. Submit a pull request

## 📄 **License**

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 **Author**

**Mohan Siva Sai T**
- Email: thotamohansivasai@gmail.com
- GitHub: [@yourusername](https://github.com/yourusername)

## 🙏 **Acknowledgments**

- Spring Boot team for the excellent framework
- JIRA for inspiration on task management features
- MySQL team for the robust database
- Open source community for various libraries

---

**Ready to transform your team's productivity! 🚀**
