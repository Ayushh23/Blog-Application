📝 Blog Application Backend

A robust, production-ready **RESTful API** for a blogging platform built with **Java Spring Boot**. This backend supports full article lifecycle management, JWT-based authentication, role-based access control, and a rich commenting system — all following clean architecture principles and industry best practices.

---

## 📌 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Project Architecture](#project-architecture)
- [Getting Started](#getting-started)
    - [Prerequisites](#prerequisites)
    - [Installation](#installation)
    - [Configuration](#configuration)
    - [Running the Application](#running-the-application)

---

## Overview

This project is the backend engine of a full-featured blogging platform. It exposes a secure REST API that supports user registration and login, article creation with SEO-friendly slugs, paginated article retrieval, and a nested comment system.

The application is designed using a **layered architecture** (Controller → Service → Repository) and follows best practices such as the **DTO pattern**, **pagination**, **global exception handling**, and comprehensive **unit testing**.

---

## Features

### 🔐 Authentication & Authorization
- JWT-based stateless authentication via Spring Security
- Secure user registration and login
- Role-based access control with two roles:
    - **AUTHOR** — can create, update, and delete their own articles
    - **READER** — can read articles and post comments

### 📄 Article Management
- Create, update, and delete articles
- Retrieve all articles with **pagination** support
- Auto-generated **SEO-friendly slugs** from article titles
- Authors can only modify their own content

### 💬 Comment System
- Authenticated users can comment on any article
- Each comment stores:
    - Comment body
    - Timestamp (created at)
    - Author information

### 🏗️ Backend Architecture
- Clean **layered architecture**: Controller → Service → Repository
- **DTO pattern** for decoupled request/response handling
- **Global exception handling** via `@ControllerAdvice`
- **Pagination** using Spring Data's `Pageable`
- Full **unit test coverage** for the service layer

---

## Tech Stack

| Technology           | Purpose                              |
|----------------------|--------------------------------------|
| Java 17+             | Core programming language            |
| Spring Boot 3.x      | Backend framework                    |
| Spring Security 6.x  | Authentication and authorization     |
| JWT (jjwt)           | Secure token-based authentication    |
| Spring Data JPA      | ORM and repository abstraction       |
| Hibernate            | JPA persistence provider             |
| H2 Database          | Embedded relational database         |
| Maven                | Dependency and build management      |
| JUnit 5              | Unit testing framework               |
| Mockito              | Mocking framework for unit tests     |

---

## Project Architecture

```
Client
  │
  ▼
Controller Layer       ← Handles HTTP requests, validates input, delegates to service
  │
  ▼
Service Layer          ← Business logic, authorization checks, DTO mapping
  │
  ▼
Repository Layer       ← Spring Data JPA interfaces, database queries
  │
  ▼
Database (MySQL / PostgreSQL)
```

Each layer communicates using **Data Transfer Objects (DTOs)** — domain entities are never exposed directly to the client.

---

## Getting Started

### Prerequisites

Ensure you have the following installed:

- [Java 17+](https://adoptium.net/)
- [Maven 3.8+](https://maven.apache.org/)
- [Git](https://git-scm.com/)
- No external database required — H2 is embedded and starts automatically

---

### Installation

**1. Clone the repository**

```bash
git clone https://github.com/your-username/blog-application-backend.git
cd blog-application-backend
```

**2. Build the project**

```bash
mvn clean install
```

---

### Configuration

This project uses an **embedded H2 database** — no external database installation needed. Update `src/main/resources/application.yml` as needed:

```yaml
spring:
  datasource:
    driver-class-name: org.h2.Driver
    url: jdbc:h2:file:./test       # Persists data to a local file named 'test'
    username: your_user_name
    password: your_password
  jpa:
    hibernate:
      ddl-auto: create             # Recreates schema on every startup
  h2:
    console:
      enabled: true
      path: /h2-console            # Access the H2 browser console here