# 🚀 Mini Project API - User Management System

A RESTful API built using Spring Boot for managing users with features like authentication, caching, logging, and global exception handling.

---

## 📌 Features

- User Registration  
- User Login Authentication  
- Get User by ID  
- Get All Users  
- Update User  
- Delete User  

### 🔥 Advanced Features
- Caching using Spring Cache  
- Global Exception Handling  
- Logging using SLF4J  
- Database Integration with JPA & Hibernate  

---

## 🛠️ Tech Stack

- Java 17  
- Spring Boot  
- Spring Data JPA  
- Hibernate  
- MySQL  
- Maven  
- Postman  

---

## 📂 Project Structure
<p>src/main/java/com/example/miniprojectapi</p>
<p>│</p>
<p>├── controller</p>
<p>├── service</p>
<p>├── repository</p>
<p>├── entity</p>
<p>├── dto</p>
<p>├── exception</p>
<p>└── config</p>


---

## ⚙️ API Endpoints

### 🔐 Authentication

| Method | Endpoint | Description |
|--------|----------|------------|
| POST   | /api/users/register | Register new user |
| POST   | /api/users/login   | Login user |

### 👤 User Management

| Method | Endpoint | Description |
|--------|----------|------------|
| GET    | /api/users/{id} | Get user by ID |
| GET    | /api/users     | Get all users |
| PUT    | /api/users/{id} | Update user |
| DELETE | /api/users/{id} | Delete user |

---

## 📥 Sample Request
<p>json</p>
<p>{</p>
  <p>"username": "riri",</p>
  <p>"password": "123",</p>
 <p> "email": "riri@gmail.com",</p>
 <p> "address": "Palembang",</p>
 <p> "usia": 29</p>
<p>}</p>

## 📥 Sample Response
<p>{</p>
 <p> "id": 1,</p>
  <p>"username": "riri",</p>
 <p>"email": "riri@gmail.com",</p>
 <p>"address": "Palembang",</p>
  <p>"usia": 29</p>
<p>}</p>

## ⚡ Caching Strategy
- getUserById() → cached by ID
- getAllUsers() → cached as list
- Cache cleared on update & delete

## 📊 Logging
- Login attempts
- Data retrieval
- Update & delete operations
- Error tracking

## ❗ Error Handling
<p>{</p>
 <p> "status": 404,</p>
 <p> "message": "User tidak ditemukan",</p>
 <p> "timestamp": "2026-04-06T12:00:00"</p>
<p>}</p>

## ▶️ How to Run
1. Clone repository
2. Setup database di application.properties
3. Run:
<p>mvn spring-boot:run</p>
4. Test via Postman

