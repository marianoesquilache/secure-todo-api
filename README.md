# Secure Todo API

A RESTful API for personal task management with JWT authentication. Each user can only access and manage their own tasks.

Built with Java, Spring Boot, Spring Security and PostgreSQL.

---

## Technologies

- Java 17
- Spring Boot
- Spring Security + JWT
- PostgreSQL
- Docker / Docker Compose
- Lombok

---

## Features

- User registration and login
- JWT-based authentication
- Each user manages only their own tasks
- Full CRUD for tasks
- Password encryption with BCrypt

---

## Getting Started

### Prerequisites

- Docker and Docker Compose installed
- Java 17+
- Maven

### Environment variables

Create a `.env` file in the root of the project:

```
DB_NAME=todolist
DB_USERNAME=your_username
DB_PASSWORD=your_password
DB_HOST_PORT=5433
JWT_SECRET=your_secret_key_min_32_characters
```

### Run with Docker Compose

```bash
docker-compose up --build
```

The API will be available at `http://localhost:8080/api/v1`

---

## API Endpoints

### Auth

| Method | Endpoint | Description | Auth required |
|--------|----------|-------------|---------------|
| POST | `/users/register` | Register a new user | No |
| POST | `/users/login` | Login and get JWT token | No |

### Todos

| Method | Endpoint | Description | Auth required |
|--------|----------|-------------|---------------|
| POST | `/todos/user/{userId}` | Create a new task | Yes |
| GET | `/todos` | Get all tasks for authenticated user | Yes |
| PUT | `/todos/{id}` | Update a task | Yes |
| DELETE | `/todos/{id}` | Delete a task | Yes |

---

## Usage Examples

### Register

```bash
POST /api/v1/users/register
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "yourpassword"
}
```

Response `201 Created`:
```json
{
  "id": 1,
  "email": "john@example.com"
}
```

### Login

```bash
POST /api/v1/users/login
Content-Type: application/json

{
  "email": "john@example.com",
  "password": "yourpassword"
}
```

Response `200 OK`:
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

### Create a task (authenticated)

```bash
POST /api/v1/todos/user/1
Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...
Content-Type: application/json

{
  "title": "Buy groceries",
  "description": "Milk, eggs and bread"
}
```

Response `201 Created`:
```json
{
  "id": 1,
  "title": "Buy groceries",
  "description": "Milk, eggs and bread",
  "userId": 1
}
```

---

## Security

- Passwords are hashed using BCrypt before storage
- Authentication is handled via JWT tokens
- Each user can only view, update and delete their own tasks
- All endpoints except `/register` and `/login` require a valid Bearer token

---

---

# Secure Todo API (Español)

API REST para la gestión personal de tareas con autenticación JWT. Cada usuario solo puede acceder y administrar sus propias tareas.

Desarrollada con Java, Spring Boot, Spring Security y PostgreSQL.

---

## Tecnologías

- Java 17
- Spring Boot
- Spring Security + JWT
- PostgreSQL
- Docker / Docker Compose
- Lombok

---

## Funcionalidades

- Registro e inicio de sesión de usuarios
- Autenticación basada en JWT
- Cada usuario gestiona únicamente sus propias tareas
- CRUD completo de tareas
- Encriptación de contraseñas con BCrypt

---

## Cómo ejecutar el proyecto

### Requisitos

- Docker y Docker Compose instalados
- Java 17+
- Maven

### Variables de entorno

Creá un archivo `.env` en la raíz del proyecto:

```
DB_NAME=todolist
DB_USERNAME=tu_usuario
DB_PASSWORD=tu_contraseña
DB_HOST_PORT=5433
JWT_SECRET=tu_clave_secreta_minimo_32_caracteres
```

### Ejecutar con Docker Compose

```bash
docker-compose up --build
```

La API estará disponible en `http://localhost:8080/api/v1`

---

## Seguridad

- Las contraseñas se almacenan encriptadas con BCrypt
- La autenticación se maneja mediante tokens JWT
- Cada usuario solo puede ver, modificar y eliminar sus propias tareas
- Todos los endpoints excepto `/register` y `/login` requieren un token Bearer válido

---

## Autor

Mariano Esquilache  
[GitHub](https://github.com/marianoesquilache) | [LinkedIn](http://linkedin.com/in/mariano-miguel-esquilache/)
