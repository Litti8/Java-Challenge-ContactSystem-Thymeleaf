# Contact System

This is a web-based application for managing contact information, developed with Spring Boot and Thymeleaf. It features a modern, layered architecture that demonstrates best practices for building full-stack web applications in Java.

## Features

- **Create** new contacts.
- **View** a list of all contacts.
- **Update** existing contact details.
- **Delete** contacts from the database.

## Technologies

- **Spring Boot:** The core framework for building the application backend.
- **Thymeleaf:** A modern server-side template engine for building dynamic web views.
- **Spring Data JPA:** For handling data persistence to a MySQL database.
- **Lombok:** To reduce boilerplate code in model classes.
- **Logback:** For robust and configurable application logging.

## How to Run Locally

### 1. Database Setup

First, you need to configure your database connection in the `src/main/resources/application.properties` file.

```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/your_database_name?createDatabaseIfNotExist=true
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# Server port
server.port=8080
```
Make sure to replace `your_database_name`, `your_username`, and `your_password` with your actual MySQL database credentials.

### 2. Build and Run the Application
Once the database is configured, you can run the application directly from your IDE by executing the ContactsApplication.java main class. 
Alternatively, you can use Maven:
```bash
mvn spring-boot:run
```
### 3. Access the Application
Open your web browser and navigate to `http://localhost:8080` to access