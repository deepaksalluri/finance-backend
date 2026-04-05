# 💰 Finance Backend API – Data Processing & Access Control

## 📌 Overview

This project is a backend system for managing financial records with secure role-based access control and dashboard analytics. It demonstrates clean architecture, REST API design, JWT authentication, and real-world backend practices.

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

* **Controller** – Handles API requests
* **Service** – Business logic & validation
* **Repository** – Database operations using JPA
* **Database** – SQLite for persistence

---

## 🔐 Authentication & Authorization

* JWT-based authentication (Bearer Token)
* Role-based access control enforced in backend
* Role extracted from token for every secured API

### 👤 Roles & Permissions

| Action        | ADMIN | ANALYST | VIEWER |
| ------------- | ----- | ------- | ------ |
| Create Record | ✅     | ❌       | ❌      |
| View Records  | ✅     | ✅       | ✅      |
| Update Record | ✅     | ❌       | ❌      |
| Delete Record | ✅     | ❌       | ❌      |
| Dashboard     | ✅     | ✅       | ✅      |
| Create Users  | ✅     | ❌       | ❌      |

---

## 💰 Core Features

### 📦 Financial Records

* Create, Read, Update, Delete records
* Fields: `amount`, `type (CREDIT/DEBIT)`, `category`, `date`, `description`
* Filter by:

  * Category
  * Type

### 📊 Dashboard Analytics

* Total Income
* Total Expenses
* Net Balance
* Category-wise totals

### 🔐 Access Control

* Only ADMIN can delete records
* Viewer cannot create records
* Analyst has read + analytics access

### ⚠️ Validation & Error Handling

* Input validation using annotations
* Global exception handling
* Proper HTTP status codes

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

## 🧪 Testing (Postman / Swagger)

1. Login:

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
  "income": 10000,
  "categoryTotals": {
    "income": 10000,
    "lunch": 1000
  },
  "balance": 9000,
  "expense": 1000
}
```

---

## 🚀 Key Highlights

* JWT-based authentication
* Role-based authorization
* Clean layered architecture
* Real-time financial analytics
* Scalable backend design

---

## 👨‍💻 Author

* Salluri Deepak

---

## 📌 Note

This project was developed as part of a backend assignment to demonstrate API design, business logic, and access control.
