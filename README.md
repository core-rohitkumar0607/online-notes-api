# Online Notes API

[![Spring Boot](https://img.shields.io/badge/SpringBoot-3.5.5-brightgreen)](https://spring.io/projects/spring-boot)
[![Java](https://img.shields.io/badge/Java-17-blue)](https://www.oracle.com/java/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)](https://www.mysql.com/)
[![License](https://img.shields.io/badge/License-MIT-yellow)](LICENSE)

---

## 📌 Project Overview

**Online Notes API** is a RESTful web service built with **Spring Boot** for managing personal notes.  
It allows users to **register**, **authenticate**, and **perform CRUD operations** on notes.  

This API is designed to be **scalable**, **secure**, and **frontend-friendly**, making it ideal for web or mobile applications.  

---

## 🚀 Features

- 🧑‍💻 **User Management** – Create and fetch users.  
- 📝 **Notes CRUD** – Create, read, update, and delete notes for each user.  
- 🔗 **One-to-Many Mapping** – User → Notes relationship using JPA & Hibernate.  
- 🌐 **RESTful Endpoints** – Easy integration with frontend apps or mobile apps.  
- 💾 **Database** – MySQL integration with JPA & Hibernate.  
- 🛠 **Validation & Exception Handling** – Ensures data integrity and proper error messages.  

---

## 🏗 Tech Stack

| Layer        | Technology                     |
|--------------|--------------------------------|
| Backend      | Spring Boot, Spring Data JPA   |
| Database     | MySQL                          |
| Build Tool   | Maven / Gradle                 |
| Validation   | Hibernate Validator (Jakarta)  |
| Testing      | Postman                        |

---

## 📂 Project Structure

src/main/java/com/example/notesapi
├── controllers # REST controllers
├── entities # JPA Entities: User, Note
├── repositories # Spring Data JPA Repositories
├── services # Service layer (business logic)
├── exception # Custom exceptions & global handlers
└── OnlineNotesApiApplication.java


---

## 📡 API Endpoints

### Users

| Method | Endpoint       | Description              |
|--------|----------------|-------------------------|
| POST   | /users         | Create a new user       |
| GET    | /users         | Get all users           |
| GET    | /users/{id}    | Get user by ID          |

**Request Example (POST /users):**

```json```
{
  "name": "Rohit",
  "email": "rohit@example.com"
}

### Notes

| Method | Endpoint                | Description                 |
|--------|-------------------------|----------------------------|
| POST   | /notes                  | Create a new note           |
| PUT    | /notes/{id}             | Update an existing note     |
| DELETE | /notes/{id}             | Delete a note               |
| GET    | /notes/user/{userId}    | Get all notes of a user     |

**Request Example (POST /notes):**

```json ```
{
  "title": "My Note",
  "content": "This is a test note",
  "user": {"id": 1}
}
## ⚙️ Setup Instructions

1. Clone the repository
  git clone https://github.com/core-rohitkumar0607/online-notes-api.git
  cd online-notes-api

2. Create MySQL Database and User
  CREATE DATABASE notesdb;
  CREATE USER 'notesuser'@'localhost' IDENTIFIED BY 'notes123';
  GRANT ALL PRIVILEGES ON notesdb.* TO 'notesuser'@'localhost';
  FLUSH PRIVILEGES;

3. Configure "application.properties"
  spring.datasource.url=jdbc:mysql://localhost:3306/notesdb
  spring.datasource.username=notesuser
  spring.datasource.password=notes123
  spring.jpa.hibernate.ddl-auto=update
  spring.jpa.show-sql=true
  spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
  server.port=8080

4. Build & Run the Application
  mvn clean install
  mvn spring-boot:run

5. Test Endpoints
  Use Postman or any API client to test endpoints at:
  http://localhost:8080/users
