# TaskFlow API – Java Spring Boot

A **RESTful Task Management API** built with Java Spring Boot, Hibernate ORM, and MySQL. Implements full CRUD operations following a clean layered architecture (Controller → Service → DAO → Database).

## 🚀 Features

- **REST API**: Full CRUD endpoints for task management
- **Layered Architecture**: Controller → Service → DAO separation of concerns
- **Hibernate ORM**: JPA entity mapping with optimized queries
- **MySQL Integration**: Persistent data storage with schema scripts
- **Spring Boot DevTools**: Hot reload for rapid development
- **Exception Handling**: Runtime exceptions for invalid resource access

## 🛠️ Tech Stack

- **Language**: Java 8
- **Framework**: Spring Boot 2.1.1
- **ORM**: Hibernate / Spring Data JPA
- **Database**: MySQL
- **Build Tool**: Maven

## 📌 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/tasks` | Create a new task |
| GET | `/api/tasks` | Get all tasks |
| GET | `/api/tasks/{id}` | Get task by ID |
| PUT | `/api/tasks` | Update a task |
| DELETE | `/api/tasks/{id}` | Delete a task |

## ⚙️ Setup & Installation

### Prerequisites
- Java 8+
- Maven
- MySQL

```bash
# Clone the repository
git clone https://github.com/divyanshu7711/taskflow-api-springboot
cd taskflow-api-springboot

# Setup MySQL database
mysql -u root -p < src/main/resources/taskflow.sql

# Update DB credentials in application.properties
nano src/main/resources/application.properties

# Build and run
mvn spring-boot:run
```

## 📖 Sample Requests

```bash
# Create a task
curl -X POST http://localhost:8080/api/tasks \
  -H 'Content-Type: application/json' \
  -d '{"title":"Write tests","description":"Unit test all APIs","status":"PENDING"}'

# Get all tasks
curl http://localhost:8080/api/tasks

# Get task by ID
curl http://localhost:8080/api/tasks/1

# Update a task
curl -X PUT http://localhost:8080/api/tasks \
  -H 'Content-Type: application/json' \
  -d '{"id":1,"title":"Write tests","description":"Updated","status":"DONE"}'

# Delete a task
curl -X DELETE http://localhost:8080/api/tasks/1
```

## 🏗️ Project Structure

```
src/main/java/com/divyanshu/taskflow/
├── TaskflowApplication.java       # Entry point
├── controller/
│   └── TaskController.java          # REST endpoints
├── service/
│   ├── TaskService.java             # Service interface
│   └── TaskServiceImpl.java         # Business logic
├── dao/
│   ├── TaskDAO.java                 # DAO interface
│   └── TaskDAOImpl.java             # Hibernate queries
└── model/
    └── Task.java                    # JPA Entity
```
