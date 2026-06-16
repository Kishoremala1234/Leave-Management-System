# Leave Management System

A console-based Leave Management System developed using Java, JDBC, and MySQL.

---

## Features

### Admin Module

- Admin Login
- View Students
- View Leave Requests
- Approve Leave Requests
- Reject Leave Requests

### Student Module

- Student Login
- Apply Leave
- View Leave History
- Logout

---

## Technologies Used

- Java
- JDBC
- MySQL
- VS Code

---

## Project Structure

```text
src
├── dao
├── model
├── util
└── main
```

---

## Screenshots

### Login Menu

![Login Menu](screenshots/admin-login.png)

### Admin Dashboard

![Admin Dashboard](screenshots/admin-dashboard.png)

### Student Dashboard

![Student Dashboard](screenshots/student-dashboard.png)

### Students Table

![Students Table](screenshots/students-table.png)

### Leave Requests Table

![Leave Requests Table](screenshots/leave-requests-table.png)

---

## Database Tables

### students

- student_id
- name
- email
- password
- department

### leave_requests

- leave_id
- student_id
- reason
- from_date
- to_date
- status

### admin

- admin_id
- username
- password

---

## Concepts Implemented

- Object-Oriented Programming
- JDBC Connectivity
- DAO Design Pattern
- CRUD Operations
- Role-Based Authentication

---

## Future Enhancements

- GUI using Java Swing
- Spring Boot REST API
- Email Notifications
- Leave Analytics Dashboard