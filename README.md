# 🛒 Microservices Sales Management System

A distributed system for managing sales, stock, and commercial data using **Spring Boot Microservices**.  
This project demonstrates **Service Orchestration** with Spring Cloud OpenFeign, secured using **JWT**, with a full **Thymeleaf + JavaScript** frontend and PDF generation.

---

## 🏗 Architecture Overview

The system is composed of **3 independent microservices**:

| Service Name          | Port  | Description                                                                 |
|-----------------------|-------|-----------------------------------------------------------------------------|
| **gestion_stock**     | 8081  | Manages product quantities (Inventory).                                     |
| **gestion_commercial**| 8082  | Handles product details, pricing, and order history.                        |
| **gestion_vente**     | 8083  | **Orchestrator**: Authentication (JWT), frontend UI, PDF generation, and communication with other services. |

---

## 🚀 Technologies Used

### Backend
- Java 17+
- Spring Boot 3+
- Spring MVC  
- Spring Data JPA  
- Spring Security + JWT  
- BCryptPasswordEncoder  
- Spring Cloud OpenFeign  

### Frontend
- Thymeleaf  
- JavaScript (Fetch API)  
- Bootstrap 5  

### Database & Tools
- MySQL  
- Maven  
- Postman  
- OpenPDF for invoice generation  

---

## ✨ Features

### 🔐 1. Security (JWT)
- Stateless authentication using JWTs.
- Custom `JwtFilter` to validate tokens on every request.
- Login endpoint: `/login`.

### 🔄 2. Microservice Orchestration (Feign)
The **Gestion Vente** service orchestrates operations:

#### Order Workflow
1. **Check & Deduct Stock**  
   Calls `gestion_stock` (`PUT`) to decrease product quantity.
2. **Register Order**  
   Calls `gestion_commercial` (`POST`) to record order details.
3. **Generate PDF Invoice**  
   Creates a real-time invoice for download.

### 🔗 3. Data Fusion Endpoint
A special endpoint combines:
- Quantity → from **Stock**
- Price + Name → from **Commercial**

Accessible at:  
`/produits/fusion`

---

## 🛠️ Setup and Installation

### ✔ Requirements
- JDK 17+
- Maven installed
- MySQL running locally or on a server

---

## 📦 Database Setup

Run the following SQL commands:

```sql
CREATE DATABASE db_stock;
CREATE DATABASE db_commercial;
CREATE DATABASE db_vente;
