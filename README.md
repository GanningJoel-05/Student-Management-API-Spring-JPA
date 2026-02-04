# Student Management System API (Spring Data JPA)

A RESTful backend API built using Spring Boot, Spring Data JPA (Hibernate), and PostgreSQL to manage student records.
This project follows a clean layered architecture (Controller → Service → Repository → Entity) and provides CRUD operations along with filtering, sorting, ranking, and search features.

---

## ✨ Features

### ✅ Core CRUD
- Add new student
- Get student by ID
- Get all students
- Update student details
- Delete a student

### ✅ Additional Functionalities
- Filter students by course
- Filter students by minimum marks
- Sort students by marks (descending)
- Fetch Top N students based on marks
- Partial update of marks using PATCH
- Search students by name using query parameters

### ✅ Error Handling
- Global exception handling implemented  
- Returns **404 Not Found** when student ID does not exist

---

## 🛠️ Tech Stack
- Java
- Spring Boot (Spring Web)
- Spring JDBC (JdbcTemplate)
- PostgreSQL
- Maven

---

## 🧱 Architecture
This project follows a structured layered design:

- **Controller Layer** – Handles REST endpoints
- **Service Layer** – Business logic
- **DAO Layer** – Database operations using JdbcTemplate
- **RowMapper** – Maps ResultSet to Student object
- **Exception Handler** – Centralized error handling

---

## 🔗 API Highlights (Endpoints)
Base URL: `/students`

- `POST /students` → Add student  
- `GET /students` → List all students  
- `GET /students/{id}` → Get student by ID  
- `PUT /students/{id}` → Update student  
- `DELETE /students/{id}` → Delete student  

Additional:
- `GET /students/course/{course}`
- `GET /students/marks/{minMarks}`
- `GET /students/sort/marks`
- `GET /students/top/{n}`
- `PATCH /students/{id}/marks/{marks}`
- `GET /students/search?name=xyz`

---

## 🧪 Testing
All endpoints are tested using **Postman**.

---

## 📸 Screenshots for Reference
- ✅ Postman request/response for POST Students
![image alt](https://github.com/GanningJoel-05/Student-Management-API-Spring-JDBC/blob/17e99332735b4abd03c173a89d6cc8df836b908d/Screenshot%202026-01-23%20163415.png)

- ✅ PostgreSQL table showing inserted data
![image alt](https://github.com/GanningJoel-05/Student-Management-API-Spring-JDBC/blob/eaadc99f7aa96fd40f73dc1bb5ca41038301767f/Screenshot%202026-01-23%20164350.png)
---

## 🚀 How to Run
1. Clone this repository  
2. Configure PostgreSQL in `application.properties`  
3. Run the application using IntelliJ / Maven  
4. Test endpoints using Postman  

---

## 👨‍💻 Author
**Ganning Joel J**  
Java Backend and Full Stack Developer
