# SpringTask — Task Management API with JWT Authentication

A modern REST API for task management built with Spring Boot 4.0.2 and Java 21, featuring secure JWT authentication, complete CRUD operations, and strict user data isolation.

## Technologies

- **Java 21**
- **Spring Boot 4.0.2**
- **Spring Security + JWT**
- **Spring Data JPA + Hibernate**
- **PostgreSQL**
- **MapStruct**
- **Lombok**
- **Maven**
- **BCrypt Encryption**

## Features

- **JWT Authentication** — Secure registration, login, and token refresh
- **User Data Isolation** — Each user can only access their own tasks
- **Task Management** — Create, read, update, and delete tasks
- **Status Tracking** — Tasks have NEW, COMPLETED statuses
- **Filtering** — Get tasks filtered by status
- **Account Management** — Delete account with password confirmation
- **Professional Error Handling** — Global exception handler with proper HTTP statuses
- **DTO Mapping** — Clean mapping between entities and DTOs using MapStruct

## API Endpoints

### Authentication (Public)

| Method | Endpoint        | Description                 |
|--------|-----------------|-----------------------------|
| POST   | `/auth/register`| Register new user           |
| POST   | `/auth/sign-in` | Login and receive JWT token |
| POST   | `/auth/refresh` | Refresh access token        |

### Tasks (Private - Requires JWT)

| Method | Endpoint                | Description                    |
|--------|-------------------------|--------------------------------|
| GET    | `/tasks`                | Get all tasks for current user |
| GET    | `/tasks/{id}`           | Get task by ID                 |
| GET    | `/tasks/status/{status}`| Get tasks filtered by status   |
| POST   | `/tasks`                | Create new task                |
| PUT    | `/tasks/{id}`           | Update task                    |
| PATCH  | `/tasks/{id}/complete`  | Mark task as completed         |
| DELETE | `/tasks/{id}`           | Delete task                    |

### User Management (Private)

| Method | Endpoint        | Description                                     |
|--------|-----------------|-------------------------------------------------|
| DELETE | `/users/delete` | Delete current user account (requires password) |
