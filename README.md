# 💰 Finance Backend API – Data Processing & Access Control

## 📌 Overview

This project is a backend system designed to manage financial records with secure role-based access control and dashboard analytics. It demonstrates clean architecture, REST API design, and real-world backend concepts such as authentication, authorization, and data processing.

---

## 🚀 Tech Stack

* **Java 18**
* **Spring Boot (Web, JPA)**
* **SQLite Database**
* **JWT (Authentication & Authorization)**
* **Swagger (API Documentation)**
* **Postman (API Testing)**

---

## 🏗️ Architecture

Client → Controller → Service → Repository → Database

* **Controller** → Handles API requests
* **Service** → Business logic & validation
* **Repository** → Database interaction using JPA
* **Database** → SQLite for persistence

---

## 🔐 Authentication & Authorization

* JWT-based authentication (Bearer Token)
* Role-based access control implemented using token claims

### Roles

| Role    | Access                      |
| ------- | --------------------------- |
| ADMIN   | Full access (CRUD + delete) |
| ANALYST | View records & dashboard    |
| VIEWER  | Read-only access            |

---

## 💰 Core Features

### 📦 Financial Records

* Create, Read, Update, Delete records
* Fields: `amount`, `type (CREDIT/DEBIT)`, `category`, `date`, `description`
* Filtering:

    * By category
    * By type

### 📊 Dashboard Analytics

* Total Income
* Total Expenses
* Net Balance
* Category-wise totals

### 🔐 Access Control

* Only **ADMIN** can delete records
* Role is securely extracted from JWT
* Prevents unauthorized operations

### ⚠️ Validation & Error Handling

* Input validation using annotations
* Global exception handling
* Meaningful error responses

---

## 📡 API Endpoints

### 🔐 Authentication

POST /auth/login?username=admin

### 👤 Users

POST /users
GET /users

### 💰 Records

POST /records
GET /records
GET /records/category/{category}
GET /records/type/{type}
PUT /records/{id}
DELETE /records/{id}

### 📊 Dashboard

GET /dashboard/summary

---

## ▶️ How to Run

```bash
mvn spring-boot:run
```

Swagger UI:

```
http://localhost:8080/swagger-ui.html
```

---

## 🧪 How to Test (Swagger / Postman)

1. Call login API:

```
POST /auth/login?username=admin
```

2. Copy JWT token

3. Add Authorization header:

```
Bearer <token>
```

4. Call APIs

---

## 📈 Sample Response

```json
{
  "income": 1000,
  "expense": 300,
  "balance": 700,
  "categoryTotals": {
    "Salary": 1000,
    "Food": 300
  }
}
```

---

## 🚀 Key Highlights

* Secure JWT authentication
* Role-based authorization
* Clean layered architecture
* Real-time financial analytics
* Production-style backend design

---

## 👨‍💻 Author

* Salluri Deepak

---

## 📌 Note

This project was developed as part of a backend assignment to demonstrate API design, data processing, and access control.
