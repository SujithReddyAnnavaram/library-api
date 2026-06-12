# Library Management REST API

A Spring Boot REST API for managing a library book system.

## Tech Stack
- Java 17
- Spring Boot 3.5
- Spring Data JPA
- MySQL
- Hibernate
- Maven

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /books/booksList | Get all books |
| POST | /books/saveBook | Add a new book |
| GET | /books/searchBook/{id} | Get book by ID |
| DELETE | /books/deleteBook/{id} | Delete book by ID |

## How to Run
1. Create MySQL database: `CREATE DATABASE Library;`
2. Update `application.properties` with your MySQL credentials
3. Run `LibraryApiApplication.java`
4. Test endpoints on `http://localhost:8080`
