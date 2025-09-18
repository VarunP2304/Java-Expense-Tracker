
# Expense Tracker - Full-Stack Java Web Application  

[![Java](https://img.shields.io/badge/Java-17+-blue)](https://openjdk.org/projects/jdk/17/)  
[![Build](https://img.shields.io/badge/Build-Maven-green)](https://maven.apache.org/)  
[![Database](https://img.shields.io/badge/Database-MySQL-orange)](https://www.mysql.com/)  
[![License](https://img.shields.io/badge/License-MIT-lightgrey)](LICENSE)  

A full-stack Java web application to manage clients and their expenses with a clean, dynamic UI. Built on enterprise-grade technologies for security, robustness, and productivity.  

---

## ✨ Features

- Manage clients with full CRUD functionality.  
- Track and organize expenses linked to each client.  
- Secure authentication with Spring Security.  
- Cascade delete ensures data integrity between clients and expenses.  
- Interactive UI built with Vaadin Flow (no separate frontend needed).  

---

## 🖥 Demo  

> _Add screenshots or a demo GIF here_  

---

## 🚀 Tech Stack  

- **Language**: Java 17+  
- **Framework**: Spring Boot (Spring Data JPA, Spring Web, Spring Security)  
- **UI**: Vaadin Flow  
- **Database**: MySQL  
- **Build Tool**: Maven  

---

## 🎯 Why This Stack  

The stack isn’t just about ticking boxes — it’s designed to reflect how real-world enterprise teams balance productivity, maintainability, and security.  

### Framework: Spring Boot + Vaadin Flow  
- **Spring Boot**:  
  - Mature ecosystem with first-class support for data access, security, and configuration.  
  - Production-proven in companies of all sizes; battle-tested documentation and community.  
  - Plays well with cloud-native tooling (Docker, Kubernetes, CI/CD).  

- **Vaadin Flow**:  
  - Pure Java UI framework — no need to juggle Angular/React build pipelines or expose REST APIs.  
  - Server-side rendering means **business logic never leaves the server**, cutting off a whole class of security issues.  
  - Tight integration with Spring Boot, which reduces boilerplate and accelerates delivery.  

**Why not Play Framework?**  
Play is capable, but Spring Boot has the momentum in today’s enterprise world. Hiring pipelines, third-party libraries, and long-term maintainability are all stronger in the Spring ecosystem.  

---

### Database: MySQL  
- **Reliability & ACID Compliance**: Financial applications need strict guarantees on consistency and durability. MySQL delivers that out of the box.  
- **Operational Familiarity**: It’s one of the most widely deployed relational databases — DevOps teams know how to tune, scale, and back it up.  
- **Ecosystem Support**: Spring Data JPA has rock-solid integrations with MySQL, minimizing impedance mismatch.  
- **Transactional Safety**: With cascade rules and proper indexing, the database enforces integrity even under concurrent load — essential when money is involved.  

**Why not NoSQL?**  
Document stores shine for flexible, unstructured data. Expenses and clients are inherently relational (1-to-many), so a relational database models this domain naturally. Using MySQL keeps the schema explicit and prevents data anomalies that would creep in with a looser model.  

---

## ⚙️ Setup & Prerequisites  

Before running the app, make sure you have:  
- Java JDK (17 or higher)  
- Apache Maven  
- MySQL Server  

---

## 🛠 Build & Run  

### 1. Database Setup  

```sql
CREATE SCHEMA expense_tracker;

```

Update credentials in `src/main/resources/application.properties`:

```properties
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD

```

_No manual table creation is needed. On the first run, the application will automatically create the tables._

### 2. Build & Run

```bash
# Clone repo
git clone <your-repo-url>
cd java-expense-tracker

# Build
./mvnw clean install

# Run from IDE (Recommended)
Run: src/main/java/com/springboot/varunp/expense_tracker/ExpenseTrackerApplication.java

```

Access the app at: [http://localhost:8080](http://localhost:8080/)

----------

## 📌 Roadmap

-   Add user authentication/roles
    
-   Export expense reports (CSV/PDF)
    
-   Containerize with Docker
    

----------

## 📜 License

This project is licensed under the MIT License. See the [LICENSE](https://chatgpt.com/c/LICENSE) file for details.
