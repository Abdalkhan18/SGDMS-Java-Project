# Security Guard Data Management System (SGDMS)
**University Assignment: Software Design & Analysis**


A Java-based desktop application designed to digitize campus security logs, replacing manual paper registers. 

## Development Team
* **Muhammad Abdal Khan** (Admin & Auth Module)
* **Muhammad Sheharyar** (Guard Operations Module)
* **Muhammad Hashir** (Supervisor & Reporting Module)

## Architecture & Design
This project was built strictly adhering to Software Engineering best practices:
* **Pattern:** Model-View-Controller (MVC)
* **UI Framework:** Java Swing
* **Design Principles:** SOLID and GRASP (Information Expert, Creator, Controller)
* **Storage:** Singleton In-Memory Central Database

## Key Features
1. **Role-Based Access Control:** Distinct routing for Admins, Guards, and Supervisors.
2. **Admin Dashboard:** Create and manage Security Guard profiles.
3. **Guard Dashboard:** Log visitor entries, link vehicle data, update exit times, and report security incidents.
4. **Supervisor Dashboard:** Filter daily activity logs, review/resolve incidents, and generate text-based daily summaries.

## How to Run the Application

This project does not require any external build tools (like Maven or Gradle). It can be compiled and run directly from the terminal.

**1. Open your terminal in the root project folder (`src` should be visible).**

**2. Compile the code:**
```bash
javac -d bin src\models\*.java src\database\*.java src\controllers\*.java src\views\*.java src\main\*.java
```
**3. Run the code:**
```bash
java -cp bin main.MainApplication
```
**Default Login Credentials**
Use these pre-configured accounts to test the system routing:

System Admin

Username: admin

Password: admin123

Supervisor

Username: super

Password: super123

(Note: Security Guard accounts must be created dynamically by the Admin before they can be used to log in).