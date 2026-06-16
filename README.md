# Habit Tracker API

A secure RESTful Habit Tracking application built using Spring Boot, Spring Security, JWT Authentication, MySQL, and Swagger/OpenAPI.

The application allows users to register, authenticate, create habits, track their progress, view dashboard statistics, and manage their daily habits through secured APIs.

---

## Features

### User Management

* User Registration
* User Login
* JWT Token Generation
* Secure Authentication and Authorization
* Retrieve Current Logged-in User Details

### Habit Management

* Create New Habits
* View All Habits
* Delete Existing Habits
* Track Habit Completion Progress

### Dashboard Analytics

* Habit Summary Dashboard
* Progress Tracking Statistics

### Security

* JWT-Based Authentication
* Password Encryption using BCrypt
* Stateless Session Management
* Spring Security Integration

### API Documentation

* Interactive Swagger UI Documentation
* OpenAPI 3 Specification

---

## Tech Stack

### Backend

* Java 17
* Spring Boot
* Spring Security
* Spring Data JPA
* JWT (JSON Web Token)

### Database

* MySQL

### Documentation

* Swagger / OpenAPI 3

### Build Tool

* Maven

### Additional Libraries

* Lombok
* Validation API

---

## Project Architecture

The project follows a layered architecture:

```text
Controller Layer
       ↓
Service Layer
       ↓
Repository Layer
       ↓
Database (MySQL)
```

### Package Structure

```text
src/main/java
│
├── controller
├── service
├── repository
├── entity
├── dto
├── security
├── exception
├── config
└── util
```

---

## API Endpoints

### Authentication & User APIs

| Method | Endpoint            | Description                              |
| ------ | ------------------- | ---------------------------------------- |
| POST   | /api/users/register | Register a new user                      |
| POST   | /api/users/login    | Authenticate user and generate JWT token |
| GET    | /api/users/me       | Retrieve currently authenticated user    |

---

### Habit APIs

| Method | Endpoint                  | Description                   |
| ------ | ------------------------- | ----------------------------- |
| GET    | /api/habits               | Retrieve all habits           |
| POST   | /api/habits               | Create a new habit            |
| PATCH  | /api/habits/{id}/progress | Update habit progress         |
| GET    | /api/habits/dashboard     | Retrieve dashboard statistics |
| DELETE | /api/habits/{id}          | Delete a habit                |

---

## API Documentation

Swagger UI is integrated for testing and exploring APIs.

### Swagger UI

![Swagger UI](screenshots/swagger_ui.png)

---

## Authentication Flow

```text
User Registration
        ↓
User Login
        ↓
JWT Token Generated
        ↓
Client Stores Token
        ↓
Token Sent In Authorization Header
        ↓
JWT Filter Validates Token
        ↓
Access Granted To Protected APIs
```

### Authorization Header Example

```http
Authorization: Bearer <jwt-token>
```

---

## Running the Application

### 1. Clone Repository

```bash
git clone https://github.com/Karthikeya26/habit-tracker.git
cd habit-tracker
```

### 2. Configure Database

Create a MySQL database and update your application properties with:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/habit_tracker
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. Build the Project

```bash
mvn clean install
```

### 4. Run the Application

```bash
mvn spring-boot:run
```

Application starts on:

```text
http://localhost:8080
```

---

## Swagger Documentation

After starting the application, access Swagger UI:

```text
http://localhost:8080/swagger-ui/index.html
```

OpenAPI JSON:

```text
http://localhost:8080/v3/api-docs
```

---

## Security Features

* JWT Authentication
* Password Encryption using BCrypt
* Stateless Authentication
* Request Authorization
* Protected API Endpoints
* Custom Authentication Filter
* Secure User Context Handling

---

## Exception Handling

The application includes centralized exception handling for:

* Resource Not Found Exceptions
* Authentication Failures
* Validation Errors
* Bad Request Exceptions
* Generic Application Exceptions

---

## Future Enhancements

* Habit Categories
* Habit Update API
* Habit Details API
* Email Notifications
* Daily Reminder Scheduler
* User Profile Management
* Docker Support
* Cloud Deployment (AWS/Azure)
* Unit & Integration Testing

---

## Learning Outcomes

This project demonstrates practical implementation of:

* REST API Development
* Spring Boot Fundamentals
* Spring Security
* JWT Authentication
* Database Integration with JPA
* Exception Handling
* API Documentation with Swagger
* Layered Architecture
* Maven Build Management
* Git & GitHub Version Control

---

## Author

**Karthikeya**

Systems Engineer | Java Backend Developer

Built as a hands-on project to strengthen expertise in Spring Boot, REST APIs, Security, and Backend Development.
