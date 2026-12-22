# Student Tracker

A RESTful Spring Boot application for creating, reading, updating, and deleting student records in a MySQL database.


## Technology Stack

- Spring Boot 4.2.0
- Spring Web MVC
- Spring Data JPA
- Hibernate
- MySQL Connector/J
- Jakarta Persistence


## Run the Application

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
| `PUT` | `/api/students` | Replace a student's data |
| `PATCH` | `/api/students/{studentId}` | Partially update a student |
| `DELETE` | `/api/students/{studentId}` | Delete a student |

### Example Requests

Create a student:

```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Denis",
    "lastName": "Uni",
    "email": "denis.uni@example.com"
  }'
```

Update a student:

```bash
curl -X PUT http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{
    "id": 1,
    "firstName": "Denis",
    "lastName": "Uni",
    "email": "updated@example.com"
  }'
```

Partially update a student:

```bash
curl -X PATCH http://localhost:8080/api/students/1 \
  -H "Content-Type: application/json" \
  -d '{
    "email": "new@example.com"
  }'
```

Delete a student:

```bash
curl -X DELETE http://localhost:8080/api/students/1
```

Unknown student IDs return HTTP `404` with a JSON error response. Other request errors return HTTP `400` through the centralized exception handler.

## Project Structure

```text
src/main/java/com/denisuni/student_tracker
├── dao                 # Spring Data JPA repository
├── entity              # JPA Student entity
├── rest                # REST controller and exception handling
├── service             # Student service interface and implementation
└── StudentTrackerApplication.java
```

## Tests

```bash
./mvnw test
```