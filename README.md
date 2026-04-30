# Water Intake Reminder App

A Java desktop application designed to help users track their daily water intake, built with a strong focus on object-oriented design and software architecture using multiple design patterns.

---

##  Overview

This application allows users to log, monitor, and manage their water consumption through an interactive desktop interface. It demonstrates clean architecture and modular design using several classic design patterns.

---

##  System Architecture

The application follows a modular and layered design approach:

- **Service Layer**  
  Abstracted business logic using interfaces (`ManagementService`) and concrete implementations (`RealManagementService`) with access control handled via Proxy pattern.

- **Command Layer**  
  Encapsulated user actions (e.g., adding entries) using the Command pattern for better separation of concerns.

- **Presentation Layer (UI)**  
  Built using Java Swing with multiple screens including Login, Signup, Dashboard, History, and Management.

- **State Management**  
  User behavior dynamically changes based on user state (Basic vs Premium).

- **Extensibility**  
  Dashboard functionality is extended using Decorator pattern without modifying core logic.

- **Integration Layer**  
  External logging systems are integrated using Adapter pattern for compatibility.

This structure improves maintainability, scalability, and separation of concerns.

---

##  Design Patterns Implemented

- Strategy Pattern (Dashboard display modes)  
- Command Pattern (User actions handling)  
- Adapter Pattern (External logging system integration)  
- Proxy Pattern (Access control)  
- Decorator Pattern (Dashboard feature extension)  
- State Pattern (User state management)  
- Builder Pattern (Water intake entry creation)  
- Prototype Pattern (Cloning entries)  

---

##  Features

- User authentication (login/signup)  
- Dashboard displaying water intake data  
- Add and track water intake entries  
- Edit and delete entries (full CRUD functionality)  
- History view for past records  
- Multiple UI display modes (grid and list)  
- Subscription / premium feature handling  
- External logging system integration  

---

##  Technologies

- Java  
- Java Swing (GUI)  
- Object-Oriented Programming (OOP)  
- Design Patterns  

---

##  Key Contributions

- Designed and implemented multiple software design patterns in a real-world application  
- Built modular architecture separating UI, business logic, and service layers  
- Developed full desktop UI using Java Swing with multiple interactive screens  
- Implemented role-based access control using Proxy pattern  
- Designed flexible dashboard system supporting multiple display strategies  
- Built complete CRUD functionality for managing water intake entries  

---

##  How to Run

1. Open the project in IntelliJ IDEA or any Java IDE  
2. Navigate to the main class (`WaterIntakeApp.java`)  
3. Run the application  

Make sure Java is installed on your system.

---

##  Project Structure

The application is structured into modular components including:

- UI Screens (Login, Dashboard, History, etc.)  
- Service Layer (Management services)  
- Design Pattern Implementations  
- User & Session Management  
- Logging & External System Integration  

---

##  Purpose

This project was developed as part of a software engineering course to apply design patterns in a real-world scenario and demonstrate clean, maintainable architecture.

---

##  Author

Salma Tamer
