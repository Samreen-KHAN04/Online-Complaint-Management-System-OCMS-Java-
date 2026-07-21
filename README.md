# 🛠️ Online Complaint Management System (OCMS)

<p align="center">
  <img src="screenshots/01_banner.png" alt="OCMS Banner" width="100%">
</p>

## 📌 Project Overview

The **Online Complaint Management System (OCMS)** is a Java-based console application developed to streamline the process of registering, tracking, managing, and resolving complaints efficiently. The system provides dedicated functionalities for both **Users** and **Administrators**, ensuring a structured complaint resolution workflow.

The application follows an object-oriented design, modular architecture, and layered implementation using Java Collections, Exception Handling, File Handling, and Service-Repository patterns.

---

# 🎯 Objectives

- Digitize complaint registration.
- Track complaint lifecycle.
- Enable administrators to manage complaints efficiently.
- Implement modular Java architecture.
- Demonstrate Object-Oriented Programming concepts.
- Build an industry-level console application.

---

# ✨ Features

## 👤 User Module

- User Registration
- Secure Login
- Submit Complaint
- Search Complaint
- View My Complaints
- Close Complaint
- View Profile

---

## 👨‍💼 Admin Module

- Secure Admin Login
- View All Complaints
- Search Complaint
- Assign Complaints
- Update Complaint Status
- Add Resolution
- View Complaint Statistics
- View Registered Users

---

# 🔄 Complaint Workflow

Open

⬇

Assigned

⬇

In Progress

⬇

Resolved

⬇

Closed

---

# 🏗️ Project Architecture

```
Presentation Layer (Main.java)

↓

Service Layer

↓

Repository Layer

↓

Model Layer
```

---

# 📂 Project Structure

```
OCMS
│
├── src
│   ├── main
│   ├── model
│   ├── repository
│   ├── service
│   ├── utility
│   └── exception
│
├── screenshots
├── README.md
└── LICENSE
```

---

# 💻 Tech Stack

### Programming Language

- Java

### Concepts Used

- Object-Oriented Programming
- Encapsulation
- Abstraction
- Inheritance
- Polymorphism
- Exception Handling
- Collections Framework
- File Handling
- Enums
- Modular Programming

### Tools

- VS Code
- Java JDK
- Git
- GitHub

---

# 🚀 How to Run

## Clone Repository

```bash
git clone <repository-url>
```

## Navigate

```bash
cd Online-Complaint-Management-System
```

## Compile

```bash
javac -d out src/model/*.java src/utility/*.java src/repository/*.java src/service/*.java src/exception/*.java src/main/Main.java
```

## Run

```bash
java -cp out main.Main
```

---

# 📚 Learning Outcomes

During this project, I strengthened my understanding of:

- Object-Oriented Programming
- Java Collections Framework
- Layered Software Architecture
- Repository-Service Design Pattern
- Exception Handling
- Modular Code Organization
- Console UI Design
- Git & GitHub Workflow
- Real-world Software Development Practices

---

# 🌟 Future Enhancements

- GUI using JavaFX
- Database Integration (MySQL)
- Email Notifications
- JWT Authentication
- REST API
- Spring Boot Backend
- Web Dashboard
- Cloud Deployment

---

# 👩‍💻 Author

**Samreen Begum**

B.Tech Information Technology

---

⭐ If you found this project useful, don't forget to Star the repository!