# Task Manager API (Spring Boot 3, Java 17)

A RESTful API to create, read, update, and delete tasks with validation, service layering, and global error handling.

---

## 📌 Tech Stack
- **Java 17**
- **Spring Boot 3** (Web, Validation)
- **Spring Data JPA** + **H2** (in-memory database)
- **JUnit 5** + **Spring Boot Test**
- **Jackson** (JSR-310 date/time support)

---

## 📂 Project Structure
src/main/java/com/yourname/taskmanager/
├── TaskManagerApplication.java
├── controller/
│ └── TaskController.java
├── dto/
│ ├── TaskRequestDto.java
│ └── TaskResponseDto.java
├── entity/
│ └── Task.java
├── enums/
│ ├── Priority.java
│ └── TaskStatus.java
├── exception/
│ ├── GlobalExceptionHandler.java
│ └── TaskNotFoundException.java
├── repository/
│ └── TaskRepository.java
└── service/
└── TaskService.java

Base URL: http://localhost:8080
H2 Console: http://localhost:8080/h2-console

JDBC URL: jdbc:h2:mem:testdb

User: sa

Password: (leave blank)

Run Tests
mvn test

📡 API Endpoints

Base URL: http://localhost:8080/api/tasks

Method	Path	Description	Success Codes
POST	/api/tasks	Create a task	201 Created
GET	/api/tasks/{id}	Get task by id	200 OK
GET	/api/tasks	List all tasks	200 OK
PUT	/api/tasks/{id}	Update a task	200 OK
DELETE	/api/tasks/{id}	Delete a task	204 No Content
📝 Example Requests
Create
curl --location 'http://localhost:8080/api/tasks' \
--header 'Content-Type: application/json' \
--data '{
"title": "Complete Spring Boot Assignment",
"description": "Build a task management API",
"status": "PENDING",
"priority": "HIGH",
"dueDate": "2025-08-20"
}'

Get All
curl --location 'http://localhost:8080/api/tasks'

Update
curl --location --request PUT 'http://localhost:8080/api/tasks/1' \
--header 'Content-Type: application/json' \
--data '{
"title": "Updated Task Title",
"description": "Updated description",
"status": "IN_PROGRESS",
"priority": "MEDIUM",
"dueDate": "2025-09-01"
}'

Delete
curl --location --request DELETE 'http://localhost:8080/api/tasks/1'

⚠️ Error Handling

Errors are normalized by GlobalExceptionHandler and returned as JSON:

400 Bad Request — Validation or parse errors

404 Not Found — Task ID does not exist

500 Internal Server Error — Unexpected server error

🎨 Static Landing Page

/ → src/main/resources/static/index.html

/docs.html → Static API documentation page (optional)