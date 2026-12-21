# Student Tracker

Student Tracker is a RESTful Spring Boot application for managing student records in a MySQL database.

## Technology Stack

- Java 25
- Spring Boot 4.2.0
- Spring MVC
- Spring Data JPA and Hibernate
- Jakarta Persistence
- MySQL
- Maven Wrapper

## Features

- Create, read, update, and persist student records
- DAO and service layers backed by JPA `EntityManager`
- REST API for listing, retrieving, creating, and updating students
- Global REST exception handling
- Environment-based database credentials



## Run

```bash
./mvnw spring-boot:run
```

The API is available at `http://localhost:8080`.

## REST Endpoints

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/students` | Get all students |
| `GET` | `/api/students/{studentId}` | Get a student by ID |
| `POST` | `/api/students` | Create a student |
| `PUT` | `/api/students` | Update a student |

Example create request:

```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Denis",
    "lastName": "Uni",
    "email": "denis.uni@example.com"
  }'
```

Example update request:

```bash
curl -X PUT http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{
    "id": 1,
    "firstName": "Denis",
    "lastName": "Uni",
    "email": "updated.example@example.com"
  }'
```

Unknown student IDs return a `404` response. Invalid or other server-side request errors return a `400` response through the centralized exception handler.

## Project Structure

```text
src/main/java
└── com/denisuni/student_tracker
    ├── dao                 # Database access
    ├── entity              # JPA entities
    ├── rest                # REST controller and exception handling
    ├── service             # Business logic
    └── StudentTrackerApplication.java
```

## Tests

```bash
./mvnw test
```