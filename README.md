# Employee Task & Attendance Management System

This is a simple Java Full Stack project for learning Spring Boot, JPA, MySQL, JWT, and REST API development.

## Features
- User registration and login
- JWT authentication
- Employee CRUD
- Attendance CRUD
- Task CRUD
- Dashboard summary
- Attendance report
- Task report

## Tech Stack
- Java 17
- Spring Boot 3
- Spring Security
- Spring Data JPA
- MySQL
- Maven

## Database
Create a MySQL database named:

```sql
create database employee_task_attendance_db;
```

## Run the Project
1. Update MySQL username and password in application.properties.
2. Run the project with Maven.

```bash
mvn spring-boot:run
```

## API Testing
Use Postman to test the APIs.

## Important Notes
- Register a user first.
- Login to get the JWT token.
- Use the token in the Authorization header as Bearer token.
