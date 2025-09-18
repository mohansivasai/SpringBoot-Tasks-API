# Task Management API Documentation

## Overview

The Task Management API provides a comprehensive RESTful interface for managing tasks. This API follows REST principles and uses standard HTTP methods and status codes.

## Base Information

- **Base URL**: `http://localhost:4040/proj06/v1/api/task`
- **Content-Type**: `application/json`
- **API Version**: v1

## Authentication

Currently, this API does not require authentication. In a production environment, consider implementing proper authentication mechanisms.

## Data Models

### TaskDTO

```json
{
  "uuid": "string (UUID)",
  "task_name": "string (required)",
  "description": "string (optional)",
  "status": "string (PENDING|IN_PROGRESS|COMPLETED)"
}
```

### ErrorResponse

```json
{
  "status": "string (HTTP status code)",
  "message": "string (error description)",
  "localdate": "string (ISO date)"
}
```

## Endpoints

### 1. Create Task

Creates a new task in the system.

**Endpoint**: `POST /v1/api/task`

**Request Body**:
```json
{
  "task_name": "Complete project documentation",
  "description": "Write comprehensive documentation for the task management API",
  "status": "PENDING"
}
```

**Response**:
- **Status**: `201 Created`
- **Body**: TaskDTO object with generated UUID

**Example Response**:
```json
{
  "uuid": "550e8400-e29b-41d4-a716-446655440000",
  "task_name": "Complete project documentation",
  "description": "Write comprehensive documentation for the task management API",
  "status": "PENDING"
}
```

**Error Responses**:
- `400 Bad Request`: Invalid request data
- `500 Internal Server Error`: Server error

---

### 2. Get All Tasks

Retrieves all tasks from the system.

**Endpoint**: `GET /v1/api/task`

**Response**:
- **Status**: `200 OK`
- **Body**: Array of TaskDTO objects

**Example Response**:
```json
[
  {
    "uuid": "550e8400-e29b-41d4-a716-446655440000",
    "task_name": "Complete project documentation",
    "description": "Write comprehensive documentation for the task management API",
    "status": "PENDING"
  },
  {
    "uuid": "6ba7b810-9dad-11d1-80b4-00c04fd430c8",
    "task_name": "Review code",
    "description": "Review the implementation for any issues",
    "status": "IN_PROGRESS"
  }
]
```

**Error Responses**:
- `500 Internal Server Error`: Server error

---

### 3. Get Task by UUID

Retrieves a specific task by its UUID.

**Endpoint**: `GET /v1/api/task/{uuid}`

**Path Parameters**:
- `uuid` (string, required): The UUID of the task to retrieve

**Response**:
- **Status**: `200 OK`
- **Body**: TaskDTO object

**Example Response**:
```json
{
  "uuid": "550e8400-e29b-41d4-a716-446655440000",
  "task_name": "Complete project documentation",
  "description": "Write comprehensive documentation for the task management API",
  "status": "PENDING"
}
```

**Error Responses**:
- `404 Not Found`: Task not found
- `500 Internal Server Error`: Server error

---

### 4. Update Task (Complete Update)

Updates a task completely, replacing all fields.

**Endpoint**: `PUT /v1/api/task/{uuid}`

**Path Parameters**:
- `uuid` (string, required): The UUID of the task to update

**Request Body**:
```json
{
  "task_name": "Updated task name",
  "description": "Updated task description",
  "status": "IN_PROGRESS"
}
```

**Response**:
- **Status**: `201 Created`
- **Body**: Updated TaskDTO object

**Example Response**:
```json
{
  "uuid": "550e8400-e29b-41d4-a716-446655440000",
  "task_name": "Updated task name",
  "description": "Updated task description",
  "status": "IN_PROGRESS"
}
```

**Error Responses**:
- `400 Bad Request`: Invalid request data
- `404 Not Found`: Task not found
- `500 Internal Server Error`: Server error

---

### 5. Update Task (Partial Update)

Updates only the specified fields of a task.

**Endpoint**: `PATCH /v1/api/task/{uuid}`

**Path Parameters**:
- `uuid` (string, required): The UUID of the task to update

**Request Body** (only include fields to update):
```json
{
  "status": "COMPLETED"
}
```

**Response**:
- **Status**: `200 OK`
- **Body**: Updated TaskDTO object

**Example Response**:
```json
{
  "uuid": "550e8400-e29b-41d4-a716-446655440000",
  "task_name": "Complete project documentation",
  "description": "Write comprehensive documentation for the task management API",
  "status": "COMPLETED"
}
```

**Error Responses**:
- `400 Bad Request`: Invalid status value or request data
- `404 Not Found`: Task not found
- `500 Internal Server Error`: Server error

---

### 6. Delete Task

Deletes a task from the system.

**Endpoint**: `DELETE /v1/api/task/{uuid}`

**Path Parameters**:
- `uuid` (string, required): The UUID of the task to delete

**Response**:
- **Status**: `204 No Content`
- **Body**: Empty

**Error Responses**:
- `404 Not Found`: Task not found
- `500 Internal Server Error`: Server error

---

## HTTP Status Codes

| Code | Description |
|------|-------------|
| 200 | OK - Request successful |
| 201 | Created - Resource created successfully |
| 204 | No Content - Request successful, no content returned |
| 400 | Bad Request - Invalid request data |
| 404 | Not Found - Resource not found |
| 500 | Internal Server Error - Server error |

## Error Handling

All errors follow a consistent format:

```json
{
  "status": "404",
  "message": "Task not found with UUID: 550e8400-e29b-41d4-a716-446655440000",
  "localdate": "2024-01-15"
}
```

## Rate Limiting

Currently, there are no rate limits implemented. In a production environment, consider implementing rate limiting to prevent abuse.

## Examples

### Complete Workflow Example

1. **Create a task**:
```bash
curl -X POST http://localhost:4040/proj06/v1/api/task \
  -H "Content-Type: application/json" \
  -d '{
    "task_name": "Learn Spring Boot",
    "description": "Complete Spring Boot tutorial",
    "status": "PENDING"
  }'
```

2. **Get all tasks**:
```bash
curl -X GET http://localhost:4040/proj06/v1/api/task
```

3. **Update task status**:
```bash
curl -X PATCH http://localhost:4040/proj06/v1/api/task/{uuid} \
  -H "Content-Type: application/json" \
  -d '{"status": "IN_PROGRESS"}'
```

4. **Complete the task**:
```bash
curl -X PATCH http://localhost:4040/proj06/v1/api/task/{uuid} \
  -H "Content-Type: application/json" \
  -d '{"status": "COMPLETED"}'
```

5. **Delete the task**:
```bash
curl -X DELETE http://localhost:4040/proj06/v1/api/task/{uuid}
```

## Testing with Swagger UI

1. Navigate to `http://localhost:4040/proj06/my-swagger-ui`
2. Explore the interactive API documentation
3. Test endpoints directly from the browser
4. View request/response examples

## Best Practices

1. **Always use UUIDs** for task identification in API calls
2. **Validate input data** before making requests
3. **Handle errors gracefully** in your client application
4. **Use appropriate HTTP methods** for different operations
5. **Include proper headers** (Content-Type: application/json)
6. **Follow RESTful conventions** for endpoint naming and behavior

## Support

For questions or issues with the API:

1. Check the [GitHub Issues](https://github.com/yourusername/springbootRest-Proj06/issues)
2. Review the main [README.md](README.md) file
3. Contact the development team
