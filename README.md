# Inventory Management API

A production-style REST API built with **Spring Boot 4**, **Java 21**, and **Spring Security** that lets administrators manage products and categories with JWT-based authentication and role-based access control.

---

## Architecture

```
Client (Postman / Frontend)
        │
        ▼
┌──────────────────┐
│  Spring Security │  ← JWT Filter validates token on every request
│  (Stateless)     │
└────────┬─────────┘
         │
         ▼
┌──────────────────┐
│   Controllers    │  AuthController · ProductController · CategoryController
└────────┬─────────┘
         │
         ▼
┌──────────────────┐
│    Services      │  Business logic · Duplicate checks · Pagination
└────────┬─────────┘
         │
         ▼
┌──────────────────┐
│  Repositories    │  Spring Data JPA
└────────┬─────────┘
         │
         ▼
┌──────────────────┐
│     MySQL        │  users · products · categories
└──────────────────┘
```

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 4 |
| Security | Spring Security + JWT (JJWT 0.11.5) |
| Persistence | Spring Data JPA + Hibernate |
| Database | MySQL 8 |
| Build | Maven |
| Docs | SpringDoc OpenAPI (Swagger UI) |
| Utilities | Lombok |
| Testing | JUnit 5 + Mockito |
| Containerization | Docker + Docker Compose |

---

## Features

- **JWT Authentication** — stateless login/register with token-based auth
- **Role-Based Access Control** — `ADMIN` can create/update/delete; `USER` can only read
- **Full CRUD** — Products and Categories
- **Pagination & Sorting** — all list endpoints support `page`, `size`, `sort`, `direction`
- **Search** — filter products/categories by name (case-insensitive, partial match)
- **Input Validation** — `@Valid` on all request bodies with meaningful error messages
- **Global Exception Handling** — consistent JSON error responses for all error types
- **DTO Pattern** — clean separation between API layer and persistence layer
- **Swagger UI** — interactive API docs at `/swagger-ui/index.html`
- **Unit Tests** — service layer fully tested with JUnit 5 + Mockito (20+ test cases)

---

## Project Structure

```
src/main/java/com/project/Inventorymanagement/
├── config/
│   ├── ApplicationConfig.java       # UserDetailsService, PasswordEncoder, AuthManager
│   ├── JwtService.java              # Token generation and validation
│   ├── JwtAuthenticationFilter.java # Per-request JWT filter
│   └── SecurityConfig.java          # Security filter chain + role rules
├── controller/
│   ├── AuthController.java
│   ├── ProductController.java
│   └── CategoryController.java
├── service/
│   ├── AuthService.java / impl/AuthServiceImpl.java
│   ├── ProductService.java / impl/ProductServiceImpl.java
│   └── CategoryService.java / impl/CategoryServiceImpl.java
├── repository/
│   ├── UserRepository.java
│   ├── ProductRepository.java
│   └── CategoryRepository.java
├── entity/
│   ├── User.java
│   ├── Product.java
│   ├── Category.java
│   └── Role.java (enum: USER, ADMIN)
├── dto/
│   ├── request/  (LoginRequest, RegisterRequest, ProductRequest, CategoryRequest)
│   └── response/ (AuthResponse, ProductResponse, CategoryResponse, PageResponse, ErrorResponse)
├── mapper/
│   ├── ProductMapper.java
│   └── CategoryMapper.java
└── exception/
    ├── ResourceNotFoundException.java
    ├── DuplicateResourceException.java
    └── handler/GlobalExceptionHandler.java
```

---

## API Endpoints

### Auth

| Method | Endpoint | Access | Description |
|---|---|---|---|
| POST | `/api/v1/auth/register` | Public | Register new user (role: USER) |
| POST | `/api/v1/auth/login` | Public | Login and receive JWT token |

### Products

| Method | Endpoint | Access | Description |
|---|---|---|---|
| GET | `/api/v1/products` | USER, ADMIN | Get all products (paginated, searchable) |
| GET | `/api/v1/products/{id}` | USER, ADMIN | Get product by ID |
| POST | `/api/v1/products` | ADMIN only | Create a product |
| PUT | `/api/v1/products/{id}` | ADMIN only | Update a product |
| DELETE | `/api/v1/products/{id}` | ADMIN only | Delete a product |

### Categories

| Method | Endpoint | Access | Description |
|---|---|---|---|
| GET | `/api/v1/categories` | USER, ADMIN | Get all categories (paginated, searchable) |
| GET | `/api/v1/categories/{id}` | USER, ADMIN | Get category by ID |
| POST | `/api/v1/categories` | ADMIN only | Create a category |
| PUT | `/api/v1/categories/{id}` | ADMIN only | Update a category |
| DELETE | `/api/v1/categories/{id}` | ADMIN only | Delete a category |

### Query Parameters (GET all endpoints)

| Param | Default | Description |
|---|---|---|
| `page` | `0` | Page number (zero-based) |
| `size` | `10` | Items per page |
| `sort` | `id` | Field to sort by |
| `direction` | `asc` | `asc` or `desc` |
| `name` | — | Filter by name (partial, case-insensitive) |

---

## Running Locally

### Prerequisites
- Java 21
- MySQL 8
- Maven 3.9+

```bash
# 1. Clone the repo
git clone https://github.com/your-username/inventory-management-api.git
cd inventory-management-api

# 2. Create MySQL database
mysql -u root -p -e "CREATE DATABASE inventorymanagement;"

# 3. Set environment variables
export DB_PASSWORD=your_mysql_password
export JWT_KEY=your_256bit_secret_key

# 4. Run
mvn spring-boot:run
```

---

## Running with Docker (Recommended)

No local MySQL needed — Docker Compose starts everything.

```bash
# 1. Clone the repo
git clone https://github.com/your-username/inventory-management-api.git
cd inventory-management-api

# 2. Create your .env file
cp .env.example .env
# Edit .env with your DB_PASSWORD and JWT_KEY

# 3. Start everything
docker compose up --build

# App will be available at http://localhost:8080
# Swagger UI: http://localhost:8080/swagger-ui/index.html
```

To stop:
```bash
docker compose down        # stop containers
docker compose down -v     # stop + delete database volume
```

---

## Running Tests

```bash
mvn test
```

The test suite covers all three service layers (Auth, Product, Category) with 20+ unit tests using JUnit 5 and Mockito — including happy paths, not-found exceptions, and duplicate-resource exceptions.

---

## Sample Request Flow

**1. Register**
```json
POST /api/v1/auth/register
{
  "name": "Alice",
  "email": "alice@example.com",
  "password": "secret123"
}
```

**2. Login → get token**
```json
POST /api/v1/auth/login
{
  "email": "alice@example.com",
  "password": "secret123"
}
// Response: { "token": "eyJhbGci..." }
```

**3. Use token in all subsequent requests**
```
Authorization: Bearer eyJhbGci...
```

---

## Environment Variables

| Variable | Description |
|---|---|
| `DB_PASSWORD` | MySQL root password |
| `JWT_KEY` | Secret key for signing JWTs (min 256-bit / 32 chars) |
| `SPRING_DATASOURCE_URL` | Full JDBC URL (auto-set in Docker Compose) |
| `PORT` | Server port (default: `8080`) |

