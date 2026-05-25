<div align="center">

# 💳 Financial Transaction System

### 🚀 Enterprise-Grade Banking & Payment Processing Platform

<img src="https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk">
<img src="https://img.shields.io/badge/SpringBoot-4.0-green?style=for-the-badge&logo=springboot">
<img src="https://img.shields.io/badge/React-JS-blue?style=for-the-badge&logo=react">
<img src="https://img.shields.io/badge/MySQL-Database-blue?style=for-the-badge&logo=mysql">
<img src="https://img.shields.io/badge/Redis-Caching-red?style=for-the-badge&logo=redis">
<img src="https://img.shields.io/badge/Kafka-EventStreaming-black?style=for-the-badge&logo=apachekafka">
<img src="https://img.shields.io/badge/Swagger-API Docs-green?style=for-the-badge&logo=swagger">

<br>
<br>

### ⚡ Secure • Scalable • Event-Driven • Enterprise Architecture

</div>

---

# 📌 Overview

The **Financial Transaction System** is a full-stack enterprise banking platform designed to handle secure financial operations such as:

- 💰 Credit Transactions
- 💸 Debit Transactions
- 🔁 Fund Transfers
- 🛡 Fraud Detection
- 📑 Audit Logging
- ⚡ Redis Caching
- 📡 Kafka Event Streaming
- 📊 Monitoring APIs

This project follows modern enterprise architecture standards using **Spring Boot Microservice Concepts**, **React Frontend**, and **MySQL Database** integration.

---

# ✨ Core Features

## 🏦 Account Management
✔ Create New Accounts  
✔ Fetch Account Details  
✔ Account Number Support  
✔ Balance Management  
✔ Optimistic Locking  

---

## 💳 Transaction Processing
✔ Credit Transactions  
✔ Debit Transactions  
✔ Money Transfers  
✔ Idempotent API Support  
✔ Transaction History APIs  

---

## 🛡 Fraud Detection Engine
✔ Dynamic Fraud Rules  
✔ Transaction Validation  
✔ Amount Monitoring  
✔ Rule-Based Security Checks  

---

## 📑 Audit Logging
✔ Transaction Audit Trails  
✔ Secure Activity Logs  
✔ Monitoring Support  

---

## ⚡ Redis Integration
✔ Account Lookup Caching  
✔ Faster API Response  
✔ Reduced Database Load  

---

## 📡 Kafka Event Streaming
✔ Transaction Success Events  
✔ Event Driven Architecture  
✔ Async Messaging Support  

---

## 📊 Monitoring Dashboard APIs
✔ Total Accounts  
✔ Total Transactions  
✔ Fraud Alerts  
✔ Monitoring Endpoints  

---

# 🖥 Tech Stack

<table>
<tr>
<td><b>Backend</b></td>
<td>

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- Redis
- Apache Kafka
- Swagger/OpenAPI
- JUnit
- Mockito

</td>
</tr>

<tr>
<td><b>Frontend</b></td>
<td>

- React JS
- Axios
- CSS3

</td>
</tr>

<tr>
<td><b>Database</b></td>
<td>

- MySQL

</td>
</tr>
</table>

---

# 🏗 System Architecture

```bash
React Frontend
       │
       ▼
Spring Boot REST APIs
       │
 ┌───────────────┐
 │ Business Logic │
 └───────────────┘
       │
 ┌───────────────┐
 │ Fraud Engine  │
 └───────────────┘
       │
 ┌───────────────┐
 │ Redis Cache   │
 └───────────────┘
       │
 ┌───────────────┐
 │ MySQL DB      │
 └───────────────┘
       │
 ┌───────────────┐
 │ Kafka Events  │
 └───────────────┘
```

---

# 📂 Project Structure

```bash
financial-transaction-system
│
├── backend
│   ├── src/main/java
│   ├── src/test/java
│   ├── pom.xml
│
├── frontend
│   ├── src
│   ├── public
│   ├── package.json
│
├── screenshots
│
├── database
│   └── financial_transaction_db.sql
│
├── postman
│   └── FinancialTransactionSystem.postman_collection.json
│
└── README.md
```

---

# ⚙ Backend Setup

## 🔹 Clone Repository

```bash
git clone https://github.com/your-username/financial-transaction-system.git
```

---

## 🔹 Navigate Backend

```bash
cd backend
```

---

## 🔹 Configure Database

Update:

```properties
src/main/resources/application.properties
```

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/financial_transaction_db
spring.datasource.username=root
spring.datasource.password=your_password
```

---

## 🔹 Start Backend Server

```bash
mvn spring-boot:run
```

### Backend Running On

```bash
http://localhost:8080
```

---

# ⚛ Frontend Setup

## 🔹 Navigate Frontend

```bash
cd frontend
```

---

## 🔹 Install Dependencies

```bash
npm install
```

---

## 🔹 Start React App

```bash
npm start
```

### Frontend Running On

```bash
http://localhost:3000
```

---

# 📡 REST API Endpoints

## 🏦 Account APIs

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/accounts` | Create Account |
| GET | `/accounts/{id}` | Fetch Account By ID |
| GET | `/accounts/number/{accountNumber}` | Fetch Account By Number |

---

## 💳 Transaction APIs

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/transactions/credit` | Credit Transaction |
| POST | `/transactions/debit` | Debit Transaction |
| POST | `/transactions/transfer` | Transfer Money |
| GET | `/transactions/history` | Transaction History |

---

# 📘 Swagger API Documentation

### Swagger UI

```bash
http://localhost:8080/swagger-ui.html
```

---

# 🧪 Unit Testing

## ✔ JUnit Testing
## ✔ Mockito Service Testing
## ✔ Repository Testing

Run tests:

```bash
mvn test
```

---

# 🔥 Enterprise Enhancements

✅ Redis Caching  
✅ Kafka Event Streaming  
✅ Fraud Detection System  
✅ Monitoring Dashboard APIs  
✅ Audit Logging  
✅ Swagger/OpenAPI  
✅ React Frontend  
✅ MySQL Integration  
✅ JUnit & Mockito Testing  
✅ Idempotent Transactions  

---

# 📸 Project Screenshots

## 🖥 Dashboard
- Account Management
- Transaction Processing
- Monitoring APIs
- Swagger UI
- MySQL Tables

---

# 👨‍💻 Developer

<div align="center">

# Gauresh Badgujar

### ☕ Java Full Stack Developer

</div>

### 🚀 Skills
- Java
- Spring Boot
- React JS
- Hibernate
- MySQL
- REST APIs
- Redis
- Kafka
- Microservices

---

# 🌟 GitHub Repository

### ⭐ If you like this project, don't forget to star the repository.

---

# 📃 License

This project is developed for educational and enterprise-level learning purposes.

---

<div align="center">

# 🚀 Thank You For Visiting

### 💻 Happy Coding

</div>
