# Task Management REST API

A comprehensive Spring Boot REST API for managing tasks with full CRUD operations, built with modern Java technologies and best practices.

## 🚀 Features

- **Full CRUD Operations**: Create, Read, Update, and Delete tasks
- **UUID-based Security**: Uses UUIDs instead of database IDs for external API access
- **Task Status Management**: Support for PENDING, IN_PROGRESS, and COMPLETED statuses
- **RESTful API Design**: Follows REST principles with proper HTTP methods and status codes
- **Database Integration**: MySQL database with JPA/Hibernate ORM
- **API Documentation**: Swagger UI integration for interactive API testing
- **Exception Handling**: Global exception handling with standardized error responses
- **Validation**: Input validation and error handling
- **Modern Java**: Built with Java 21 and Spring Boot 3.5.5

## 🏗️ Architecture

This project follows a layered architecture pattern:

```
┌─────────────────┐
│   Controller    │ ← REST API Layer
├─────────────────┤
│    Service      │ ← Business Logic Layer
├─────────────────┤
│   Repository    │ ← Data Access Layer
├─────────────────┤
│    Database     │ ← MySQL Database
└─────────────────┘
```

### Key Components

- **TaskController**: REST endpoints for task operations
- **TaskService**: Business logic and data transformation
- **TaskRepository**: Database operations using Spring Data JPA
- **Task Entity**: JPA entity with UUID generation
- **TaskDTO**: Data Transfer Object for API communication
- **GlobalExceptionHandler**: Centralized exception handling

## 🛠️ Technology Stack

- **Java**: 21
- **Spring Boot**: 3.5.5
- **Spring Data JPA**: Database operations
- **MySQL**: Database
- **Lombok**: Reduces boilerplate code
- **Swagger/OpenAPI**: API documentation
- **Maven**: Build tool

## 📋 Prerequisites

Before running this application, ensure you have:

- Java 21 or higher
- Maven 3.6 or higher
- MySQL 8.0 or higher
- IDE (IntelliJ IDEA, Eclipse, or VS Code)

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone <your-repository-url>
cd springbootRest-Proj06
```

### 2. Database Setup

1. Create a MySQL database named `taskdb`:
```sql
CREATE DATABASE taskdb;
```

2. Update the database credentials in `src/main/resources/application.properties`:
```properties
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. Run the Application

#### Option 1: Using Maven
```bash
mvn spring-boot:run
```

#### Option 2: Using IDE
Run the `SpringbootRestProj06Application.java` class directly from your IDE.

### 4. Access the Application

- **API Base URL**: `http://localhost:4040/proj06/v1/api/task`
- **Swagger UI**: `http://localhost:4040/proj06/my-swagger-ui`
- **API Docs**: `http://localhost:4040/proj06/my-api-docs`

## 📚 API Documentation

### Base URL
```
http://localhost:4040/proj06/v1/api/task
```

### Endpoints

#### 1. Create a Task
```http
POST /v1/api/task
Content-Type: application/json

{
    "task_name": "Complete project documentation",
    "description": "Write comprehensive documentation for the task management API",
    "status": "PENDING"
}
```

**Response:**
```json
{
    "uuid": "550e8400-e29b-41d4-a716-446655440000",
    "task_name": "Complete project documentation",
    "description": "Write comprehensive documentation for the task management API",
    "status": "PENDING"
}
```

#### 2. Get All Tasks
```http
GET /v1/api/task
```

**Response:**
```json
[
    {
        "uuid": "550e8400-e29b-41d4-a716-446655440000",
        "task_name": "Complete project documentation",
        "description": "Write comprehensive documentation for the task management API",
        "status": "PENDING"
    }
]
```

#### 3. Get Task by UUID
```http
GET /v1/api/task/{uuid}
```

**Response:**
```json
{
    "uuid": "550e8400-e29b-41d4-a716-446655440000",
    "task_name": "Complete project documentation",
    "description": "Write comprehensive documentation for the task management API",
    "status": "PENDING"
}
```

#### 4. Update Task (Complete Update)
```http
PUT /v1/api/task/{uuid}
Content-Type: application/json

{
    "task_name": "Complete project documentation",
    "description": "Write comprehensive documentation for the task management API",
    "status": "IN_PROGRESS"
}
```

#### 5. Update Task (Partial Update)
```http
PATCH /v1/api/task/{uuid}
Content-Type: application/json

{
    "status": "COMPLETED"
}
```

#### 6. Delete Task
```http
DELETE /v1/api/task/{uuid}
```

**Response:** `204 No Content`

### HTTP Status Codes

- `200 OK`: Successful GET, PATCH operations
- `201 Created`: Successful POST, PUT operations
- `204 No Content`: Successful DELETE operation
- `400 Bad Request`: Invalid request data
- `404 Not Found`: Resource not found
- `500 Internal Server Error`: Server error

### Error Response Format

```json
{
    "status": "404",
    "message": "Task not found with UUID: 550e8400-e29b-41d4-a716-446655440000",
    "localdate": "2024-01-15"
}
```

## 🧪 Testing the API

### Using cURL

#### Create a Task
```bash
curl -X POST http://localhost:4040/proj06/v1/api/task \
  -H "Content-Type: application/json" \
  -d '{
    "task_name": "Test Task",
    "description": "This is a test task",
    "status": "PENDING"
  }'
```

#### Get All Tasks
```bash
curl -X GET http://localhost:4040/proj06/v1/api/task
```

#### Get Task by UUID
```bash
curl -X GET http://localhost:4040/proj06/v1/api/task/{uuid}
```

#### Update Task
```bash
curl -X PUT http://localhost:4040/proj06/v1/api/task/{uuid} \
  -H "Content-Type: application/json" \
  -d '{
    "task_name": "Updated Task",
    "description": "This is an updated task",
    "status": "IN_PROGRESS"
  }'
```

#### Delete Task
```bash
curl -X DELETE http://localhost:4040/proj06/v1/api/task/{uuid}
```

### Using Swagger UI

1. Navigate to `http://localhost:4040/proj06/my-swagger-ui`
2. Explore the available endpoints
3. Test the API directly from the browser

## 📁 Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/example/demo/
│   │       ├── controller/
│   │       │   └── TaskController.java
│   │       ├── dto/
│   │       │   └── TaskDTO.java
│   │       ├── error/
│   │       │   └── ErrorResponse.java
│   │       ├── exception/
│   │       │   ├── BadRequestException.java
│   │       │   ├── GlobalExceptionHandler.java
│   │       │   └── ResourceNotFoundException.java
│   │       ├── model/
│   │       │   └── Task.java
│   │       ├── repository/
│   │       │   └── ITaskRepository.java
│   │       ├── requestmapping/
│   │       │   └── TasktoDTOConverter.java
│   │       ├── service/
│   │       │   ├── ITaskService.java
│   │       │   └── TaskServiceImpl.java
│   │       └── SpringbootRestProj06Application.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/
        └── com/example/demo/
            └── SpringbootRestProj06ApplicationTests.java
```

## ⚙️ Configuration

### Application Properties

The application configuration is located in `src/main/resources/application.properties`:

```properties
# Application Configuration
spring.application.name=springbootRest-Proj06
server.port=4040
server.servlet.context-path=/proj06

# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/taskdb?createDatabaseIfNotExist=true
spring.datasource.username=your_username
spring.datasource.password=your_password

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# Swagger Configuration
springdoc.swagger-ui.path=/my-swagger-ui
springdoc.api-docs.path=/my-api-docs
```

## 🔧 Development

### Building the Project

```bash
mvn clean compile
```

### Running Tests

```bash
mvn test
```

### Packaging the Application

```bash
mvn clean package
```

This creates a WAR file in the `target/` directory that can be deployed to a servlet container.

## 🚀 Deployment

### Local Deployment

1. Build the application: `mvn clean package`
2. Run the JAR file: `java -jar target/springbootRest-Proj06-0.0.1-SNAPSHOT.war`

### Production Deployment

1. Update database configuration for production
2. Set appropriate logging levels
3. Configure security settings
4. Deploy to your preferred application server (Tomcat, Jetty, etc.)

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/new-feature`
3. Commit your changes: `git commit -am 'Add new feature'`
4. Push to the branch: `git push origin feature/new-feature`
5. Submit a pull request

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Author

**Your Name**
- GitHub: [@yourusername](https://github.com/yourusername)
- Email: your.email@example.com

## 🙏 Acknowledgments

- Spring Boot team for the excellent framework
- MySQL team for the robust database
- Lombok team for reducing boilerplate code
- OpenAPI/Swagger team for API documentation tools

## 📞 Support

If you encounter any issues or have questions:

1. Check the [Issues](https://github.com/yourusername/springbootRest-Proj06/issues) page
2. Create a new issue with detailed information
3. Contact the maintainer

---

**Happy Coding! 🎉**
