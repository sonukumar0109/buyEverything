					E-Commerce Backend System

A backend application for an E-Commerce platform built using Java, Spring Boot, Spring Data JPA, Hibernate, PostgreSQL, Docker, and Microservices Architecture.

This project demonstrates the development of RESTful APIs, database integration, entity relationships, DTO architecture, Docker containerization, and migration from a monolithic application to microservices.

🚀 Features
User Management – Create, fetch, update, and manage users.
Product Management – Product CRUD operations.
Address Management – User and address entity relationships.
Shopping Cart – Add, remove, and fetch cart items.
Order Management – Place and manage customer orders.
DTO Architecture – Separate API models from database entities.
RESTful APIs – Structured REST API design.
Database Integration – PostgreSQL with Spring Data JPA and Hibernate.
API Gateway – Unified entry point for microservices.
Docker Support – Containerization of applications.
Docker Compose – Multi-container application setup.
Spring Boot Actuator – Application monitoring and health checks.
🛠️ Tech Stack
Technology	Purpose
Java	Backend Programming
Spring Boot	Backend Framework
Spring Web	REST APIs
Spring Data JPA	Database Operations
Hibernate	ORM
PostgreSQL	Relational Database
H2 Database	In-Memory Database
Docker	Containerization
Docker Compose	Container Orchestration
Spring Boot Actuator	Monitoring
Maven	Dependency Management
🏗️ Architecture

The project initially follows a Monolithic Architecture and is then refactored into a Microservices Architecture.

Microservices
User Service
Product Service
Order Service
API Gateway
📂 Project Structure
text
ecommerce-backend/
│
├── user-service/
│
├── product-service/
│
├── order-service/
│
├── api-gateway/
│
├── docker-compose.yml
│
└── README.md


Note: Update this structure according to your actual repository.

⚙️ Getting Started
Prerequisites
Java JDK
Maven
Docker
Docker Compose
PostgreSQL (if running without Docker)
Clone Repository
bash
git clone YOUR_GITHUB_REPOSITORY_URL
cd ecommerce-backend

Run Using Docker Compose
bash
docker compose up --build

Stop Containers
bash
docker compose down

📡 API Modules
User Service
Create User
Get All Users
Get User By ID
Update User
Product Service
Create Product
Get Products
Update Product
Delete Product
Cart Module
Add Product to Cart
Remove Product from Cart
Fetch User Cart
Order Service
Place Order
Manage Order Details

Refer to the individual service documentation for actual API endpoints.

📊 Monitoring

Spring Boot Actuator is used for application monitoring and debugging.

Supported endpoints depend on the application configuration.

🐳 Docker Support

The application uses Docker to containerize backend services and Docker Compose to manage multiple containers.

🎯 Learning Outcomes
Building REST APIs using Spring Boot.
Implementing layered backend architecture.
Understanding JPA and Hibernate.
Designing entity relationships.
Implementing DTO patterns.
Integrating PostgreSQL.
Working with Docker and Docker Compose.
Understanding Monolithic vs Microservices Architecture.
Building an API Gateway-based architecture.
👨‍💻 Author : Sonu Kumar

GitHub: (https://github.com/sonukumar0109/buyEverything)

Technology	Purpose
Java	Backend Programming
Spring Boot	Backend Framework
Spring Web	REST APIs
Spring Data JPA	Database Operations
Hibernate	ORM
PostgreSQL	Relational Database
H2 Database	In-Memory Database
Docker	Containerization
Docker Compose	Container Orchestration
Spring Boot Actuator	Monitoring
Maven	Dependency Management

🏗️ Architecture
The project initially follows a Monolithic Architecture and is then refactored into a Microservices Architecture.

Microservices
User Service
Product Service
Order Service
API Gateway
