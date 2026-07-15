# User Manual

## How to Run the Project
1. Open the project in VS Code.
2. Create a MySQL database named employee_task_attendance_db.
3. Update the database username and password in application.properties.
4. Run the Spring Boot application.
5. Use Postman to test the APIs.

## Login Flow
1. Register a user using /auth/register.
2. Login using /auth/login.
3. Copy the JWT token from the response.
4. Add the token in the Authorization header as Bearer token.

## Main API Endpoints
- Auth
  - POST /auth/register
  - POST /auth/login
- Employees
  - GET /employees
  - GET /employees/{id}
  - POST /employees
  - PUT /employees
  - DELETE /employees/{id}
- Attendance
  - GET /attendances
  - GET /attendances/{id}
  - POST /attendances
  - PUT /attendances
  - DELETE /attendances/{id}
- Tasks
  - GET /tasks
  - GET /tasks/{id}
  - POST /tasks
  - PUT /tasks
  - DELETE /tasks/{id}
- Dashboard
  - GET /dashboard
- Reports
  - GET /reports/attendance
  - GET /reports/task
