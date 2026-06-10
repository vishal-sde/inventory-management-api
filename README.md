# Inventory Management API

A production-style REST API built using Spring Boot that allows administrators to manage products and categories with JWT-based authentication and role-based authorization.

## Features

- JWT Authentication & Authorization
- Role Based Access Control (ADMIN, USER)
- Product CRUD Operations
- Category CRUD Operations
- Pagination & Sorting
- Input Validation
- Global Exception Handling
- Layered Architecture
- DTO Pattern
- Spring Data JPA & Hibernate

## Tech Stack

- Java 21
- Spring Boot
- Spring Security
- JWT
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Lombok

## Project Structure

src/main/java
├── controller
├── service
├── repository
├── entity
├── dto
├── mapper
├── security
├── exception
└── config

## API Endpoints

### Authentication

POST /api/v1/auth/register

POST /api/v1/auth/login

### Categories

GET /api/v1/categories

GET /api/v1/categories/{id}

POST /api/v1/categories

PUT /api/v1/categories/{id}

DELETE /api/v1/categories/{id}

### Products

GET /api/v1/products

GET /api/v1/products/{id}

POST /api/v1/products

PUT /api/v1/products/{id}

DELETE /api/v1/products/{id}

## Running Locally

1. Clone the repository

```bash
git clone <repo-url>
```

2. Create MySQL database

```sql
CREATE DATABASE inventory_db;
```

3. Configure application.yml

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/inventory_db
    username: root
    password: your_password
```

4. Run the application

```bash
mvn spring-boot:run
```

5. Access Swagger UI

```
http://localhost:8080/swagger-ui/index.html
```

## Future Improvements

- Docker Support
- Unit Testing (JUnit + Mockito)
- Integration Testing
- Redis Caching
- API Documentation Improvements
- CI/CD Pipeline
