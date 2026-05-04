# 📋 Smart Task Management System

A scalable **RESTful Task Management Backend** built with **Java**, **Spring Boot**, and **MySQL**. Implements enterprise-level layered architecture with full CRUD operations, input validation, and exception handling.

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 17 |
| Framework | Spring Boot 3.2 |
| ORM | Spring Data JPA + Hibernate |
| Database | MySQL |
| Validation | Jakarta Validation |
| API Testing | Postman |
| Build Tool | Maven |

---

## 🏗️ Architecture

```
Controller Layer  →  Service Layer  →  Repository Layer  →  MySQL Database
     ↕                    ↕
   DTOs           Exception Handling
```

- **Controller** – Handles HTTP requests and responses
- **Service** – Business logic and transaction management
- **Repository** – Data access using Spring Data JPA
- **Model** – JPA entities mapped to database tables
- **DTO** – Data Transfer Objects for clean API contracts
- **Exception** – Global exception handling with structured error responses

---

## 🚀 Getting Started

### Prerequisites
- Java 17+
- MySQL 8.0+
- Maven 3.8+

### Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/somasairakesh/smart-task-management.git
   cd smart-task-management
   ```

2. **Create MySQL database**
   ```sql
   CREATE DATABASE task_management_db;
   ```

3. **Update credentials** in `src/main/resources/application.properties`
   ```properties
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

4. **Build and run**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

   Server starts at: `http://localhost:8080`

---

## 📡 API Endpoints

### Task Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/tasks` | Create a new task |
| `GET` | `/api/tasks` | Get all tasks |
| `GET` | `/api/tasks/{id}` | Get task by ID |
| `PUT` | `/api/tasks/{id}` | Update a task |
| `DELETE` | `/api/tasks/{id}` | Delete a task |
| `PATCH` | `/api/tasks/{id}/status?status=` | Update task status only |
| `GET` | `/api/tasks/status/{status}` | Filter by status |
| `GET` | `/api/tasks/priority/{priority}` | Filter by priority |
| `GET` | `/api/tasks/assignee/{name}` | Filter by assignee |
| `GET` | `/api/tasks/search?keyword=` | Search tasks |

### Sample Request Body (POST /api/tasks)
```json
{
  "title": "Implement Login Feature",
  "description": "Set up JWT-based authentication for the app",
  "status": "TODO",
  "priority": "HIGH",
  "assignedTo": "Rakesh",
  "dueDate": "2026-02-01T10:00:00"
}
```

### Task Status Options
`TODO` | `IN_PROGRESS` | `COMPLETED` | `ON_HOLD` | `CANCELLED`

### Task Priority Options
`LOW` | `MEDIUM` | `HIGH` | `CRITICAL`

---

## ✨ Key Features

- ✅ Full CRUD operations via RESTful APIs
- ✅ Layered architecture (Controller → Service → Repository)
- ✅ Dependency Injection & IoC via Spring Framework
- ✅ Input validation with meaningful error messages
- ✅ Global exception handling with structured error responses
- ✅ Transaction management with `@Transactional`
- ✅ Custom queries using Spring Data JPA
- ✅ Task filtering by status, priority, and assignee
- ✅ Keyword search across title and description

---

## 👤 Author

**Soma Sai Rakesh Madamanchi**  
B.Tech in AI & Data Science — VVIT, Guntur  
📧 somasairakesh@gmail.com
