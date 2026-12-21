# Student Tracker

A Spring Boot application for managing student data through a REST interface and a MySQL database.

## Technologies

- Java 25
- Spring Boot 4.2
- Spring Web MVC
- Spring Data JPA / Hibernate
- MySQL
- Maven
- Jakarta Persistence

## Features

- Manage student records as JPA entities
- Save and retrieve students from the database
- CRUD operations using DAO and EntityManager
- REST endpoint for retrieving all students
- Centralized exception handling for REST requests
- Database credentials configured through environment variables


## Run the Application

```bash
./mvnw spring-boot:run
```

The application starts at:

```text
http://localhost:8080
```

## REST Endpoints

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/students` | Get all students |
| `GET` | `/api/students/{studentId}` | Get a student from the in-memory list |

## Project Structure

```text
src/main/java
├── dao                 # Database access and operations
├── entity              # JPA Student entity
└── rest                # REST controller and exceptions
```