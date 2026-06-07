# TaskFlow API

This is a simple REST API project I made using Spring Boot and MySQL. It is basically a task manager where you can create, read, update and delete tasks using API calls.

I made this project to practice Spring Boot and understand how REST APIs work with a database.

## Features

- Create a task
- Get all tasks
- Get one task by id
- Update a task
- Delete a task

## Tech Stack

- Java
- Spring Boot
- Hibernate / JPA
- MySQL
- Maven

## How to run

Make sure you have Java and MySQL installed.

First create the database, I have added a sql file, just run that

```
mysql -u root -p < src/main/resources/taskflow.sql
```

then update your db username and password in application.properties

```
spring.datasource.username=root
spring.datasource.password=yourpassword
```

then run the project

```
mvn spring-boot:run
```

API will start on port 8080

## API Endpoints

| Method | URL | What it does |
|--------|-----|--------------|
| POST | /api/tasks | add new task |
| GET | /api/tasks | get all tasks |
| GET | /api/tasks/{id} | get one task |
| PUT | /api/tasks | update task |
| DELETE | /api/tasks/{id} | delete task |

## Testing

You can test using Postman. Just send JSON like this for creating a task

```json
{
  "title": "my task",
  "description": "some description",
  "status": "PENDING"
}
```

## Note

- I am still learning Spring Boot so code might not follow all best practices
- error handling is basic right now
- planning to add more features later like authentication etc
