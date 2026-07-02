# DriveHUB - Driving School Management System 🚗

DriveHUB is a comprehensive, full-stack web application designed to digitalize and streamline the daily operations of a modern driving school. From managing student enrollments and processing payments to scheduling complex driving lessons, the system provides an end-to-end management solution.

## 🎯 What is this system?

This system acts as the central nervous system for a driving school. It replaces manual paperwork and fragmented spreadsheets with a unified dashboard. The system ensures that:
- **Admins** can oversee the entire operation, track revenue, and manage the fleet.
- **Instructors** can view their assigned students and schedules.
- **Students** can easily enroll, track their progress (Theory -> Practical -> Exam), and view their lesson schedules.

## 🛠️ Technologies Used

The application is built using a modern decoupled architecture, separating the frontend presentation from the backend business logic.

### **Backend (The Brains)**
- **Java 17**: The core programming language.
- **Spring Boot 3**: The framework used to build robust RESTful APIs quickly.
- **Spring Security & JWT**: Ensures secure authentication and authorization. Passwords are encrypted using **BCrypt**.
- **Spring Data JPA & Hibernate**: Maps Java objects to database tables, handling all data persistence efficiently.
- **MySQL**: The relational database used to store all persistent data reliably.
- **Maven**: For dependency management and building the project.

### **Frontend (The Face)**
- **HTML5 & Vanilla JavaScript**: For clean, dependency-free logical rendering and DOM manipulation.
- **Bootstrap 5**: A responsive CSS framework ensuring the application looks perfect on both mobile devices and large desktop monitors.
- **Custom CSS (Glassmorphism & Modern UI)**: Implementing visually stunning elements, dynamic hover effects, and modern aesthetics.
- **Lucide Icons**: Beautiful, lightweight iconography.

## ✨ Key Features & Modules

### 1. 🔐 Advanced Authentication & Security
- **Role-Based Access Control (RBAC):** Distinct dashboards and permissions for Admins, Instructors, and Students.
- **Flexible Login:** Users can log in using *either* their registered Email or Username.
- **Stateless Security:** Uses JSON Web Tokens (JWT) for secure API requests, eliminating the need for server-side sessions.

### 2. 👥 User Management
- **Student Profiles:** Tracks a student's chosen package, payment status, and their current training phase (`Theory`, `Practical`, or `Exam`).
- **Instructor Profiles:** Manages instructor details, their specializations, and the transmission type they teach (Manual/Auto).

### 3. 📦 Package & Pricing Engine
- Supports dynamic course packages (e.g., *Motorcycle Pack*, *Light Vehicle Pack*, *Combo Pack*).
- Defines theory hours, practical hours, pricing, and license categories for each package.
- Displayed elegantly on the frontend in a clean, uniform grid.

### 4. 💳 Intelligent Payment Processing
- **Smart Status Tracking:** If a student initiates a payment, it is marked as `Pending`. If an Admin or Instructor adds a payment manually (e.g., cash in hand), it is instantly marked as `Paid`.
- **Dashboard Analytics:** Calculates total revenue and tracks the number of verified transactions.

### 5. 📅 Validation-Driven Scheduling
- A robust engine to assign students and instructors to specific vehicles at specific times.
- **Strict Business Rules (Validations):** 
  - A student *cannot* be scheduled if they have unpaid dues.
  - A student *cannot* be scheduled for driving sessions if they haven't reached the required training phase (Theory Training).

### 6. 🚗 Fleet (Vehicle) Management
- Maintains a registry of all driving school vehicles.
- Tracks Vehicle Type, Transmission (Auto/Manual), and current operational status.

## 🚀 How it all connects

When a user visits the site, the **Frontend** serves the static UI files. When an action is taken (like logging in or booking a package), the Javascript `fetch` API makes an HTTP request to the **Spring Boot Backend**. 

The Backend receives the request, verifies the user's JWT token via **Spring Security**, processes the business logic using **Services**, queries the **MySQL Database** via **JPA Repositories**, and returns a JSON response back to the frontend to update the UI dynamically. 

This architecture makes the system highly scalable, fast, and completely secure.
