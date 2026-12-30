# Library Management REST API

A learning project that evolves the original Java + JDBC library program into a REST API using Java 21, Spring Boot, Spring Data JPA and MySQL.

## Features

- Create, view, update and delete books
- Issue and return books
- Validate required book fields
- Prevent duplicate ISBN values
- Return clear HTTP errors for missing books and invalid issue/return actions

## Tech stack

- Java 21
- Spring Boot 3.5
- Spring Web
- Spring Data JPA / Hibernate
- MySQL
- Maven

## Requirements

- JDK 21
- MySQL Server
- Maven 3.6+ (or use the Maven Wrapper if added)

## Configure database

Create a MySQL database (or allow the configured URL to create it):

```sql
CREATE DATABASE library_db;
```

Set your database credentials as environment variables. Do not commit real passwords:

Windows PowerShell:
```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/library_db?createDatabaseIfNotExist=true"
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_mysql_password"
```

## Run

From this directory:

```bash
mvn spring-boot:run
```

The API starts at `http://localhost:8080`.

## API endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/books | List all books |
| GET | /api/books/{id} | Get one book |
| POST | /api/books | Add a book |
| PUT | /api/books/{id} | Update a book |
| PATCH | /api/books/{id}/issue | Issue a book |
| PATCH | /api/books/{id}/return | Return a book |
| DELETE | /api/books/{id} | Delete a book |

### Example: create a book

Request:
```http
POST /api/books
Content-Type: application/json

{
  "title": "Effective Java",
  "author": "Joshua Bloch",
  "isbn": "9780134685991"
}
```

## Notes

This is the first backend module. Authentication, member management, borrowing history, automated tests, API documentation and deployment are planned for later iterations. The current API is not intended for production use yet.
