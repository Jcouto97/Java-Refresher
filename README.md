# Java CRUD Application

## Description
Functioning skeletal Java CRUD application to test out database relationships.

## Technologies Used

- **Java** - Programming language
- **Spring Boot** - Application framework
- **Spring Data JPA** - Data persistence and ORM
- **Hibernate** - JPA implementation
- **MySQL** - Relational database
- **Maven** - Dependency management and build tool

## Features

- RESTful API endpoints for CRUD operations
- Database relationship management:
  - One-to-One (Instructor ↔ InstructorDetail)
  - One-to-Many (Instructor ↔ Courses)
  - Many-to-Many (Students ↔ Courses)

## Entities

- **Instructor** - Instructor information
- **InstructorDetail** - Additional instructor details
- **Course** - Course information
- **Student** - Student information

## Project Structure

```
src/main/java/com/luv2code/crudcomtabelas/
├── entity/          # JPA entities
├── dao/             # JPA repositories
├── service/         # Service layer
└── rest/            # REST controllers
```

## Running the Application

1. Configure your database connection in `application.properties`
2. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```
3. Access the API endpoints at `http://localhost:8080`
