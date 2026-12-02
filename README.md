# Access Control & Secrets Governance System

## 1. Project Overview

The Access Control & Secrets Governance System is a Java-based console application designed to manage users, roles, permissions, access requests, and secret metadata.

The system follows the Role-Based Access Control (RBAC) approach, where users are assigned different roles such as Admin, Manager, and Employee. Each role has specific permissions to access application features.

The application also maintains audit logs and monitors secret expiry dates to support basic secrets governance.

This project is developed as a beginner-level Java college mini project without using a database.

---

## 2. Project Objectives

- To develop a role-based access control system.
- To manage users and their assigned roles.
- To restrict access based on user permissions.
- To allow users to submit access requests.
- To manage secret metadata and expiry dates.
- To maintain audit logs of system activities.
- To understand Java Object-Oriented Programming concepts.

---

## 3. Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application development |
| VS Code | Code editor |
| JDK | Java compilation and execution |
| ArrayList | In-memory data storage |
| Scanner | Console input |
| LocalDate | Date and expiry management |

---

## 4. Software Requirements

- Operating System: Windows 10/11
- Programming Language: Java
- JDK Version: JDK 8 or above
- Code Editor: Visual Studio Code
- Database: Not required
- Interface: Console-based application

---

## 5. Project Modules

### 5.1 User Management
- Add new users.
- Display all users.
- Search users by ID.
- Update user information.
- Delete users.

### 5.2 Role-Based Access Control
- Admin role.
- Manager role.
- Employee role.
- Permission verification.
- Access restriction based on roles.

### 5.3 Access Request Management
- Submit access requests.
- Display pending requests.
- Approve access requests.
- Reject access requests.

### 5.4 Secrets Governance
- Add secret metadata.
- Display secret inventory.
- Monitor expiry dates.
- Deactivate secret records.

### 5.5 Audit Log Management
- Record important activities.
- Store the user responsible for each activity.
- Record date and time.
- Display audit history.

---

## 6. Role Permissions

| Feature | Admin | Manager | Employee |
|---|---|---|---|
| View Users | Yes | Yes | No |
| Add Users | Yes | No | No |
| Update Users | Yes | No | No |
| Delete Users | Yes | No | No |
| View Secrets | Yes | Yes | Yes |
| Manage Secrets | Yes | Yes | No |
| Submit Requests | Yes | No | Yes |
| Approve Requests | Yes | Yes | No |
| View Audit Logs | Yes | Yes | No |

---

## 7. Folder Structure

```text
AccessControlSecretsGovernance/
|
|-- src/
|   |-- Main.java
|   |
|   |-- model/
|   |   |-- User.java
|   |   |-- Role.java
|   |   |-- Permission.java
|   |   |-- SecretMetadata.java
|   |   |-- AccessRequest.java
|   |   `-- AuditLog.java
|   |
|   `-- service/
|       |-- UserService.java
|       |-- AccessControlService.java
|       |-- SecretsService.java
|       `-- AuditService.java
|
|-- out/
|
`-- README.md
```

---

## 8. How to Run the Project

### Step 1: Open the Project

Open the project folder in Visual Studio Code.

### Step 2: Open Terminal

Open the VS Code terminal.

### Step 3: Create Output Folder

```powershell
New-Item -ItemType Directory -Force out
```

### Step 4: Compile Java Files

```powershell
$files = Get-ChildItem -Recurse -Filter *.java |
ForEach-Object { $_.FullName }

javac -d out $files
```

### Step 5: Execute the Application

```powershell
java -cp out Main
```

---

## 9. Default Login Details

The application creates a default administrator account when it starts.

| Field | Value |
|---|---|
| User ID | 1 |
| Name | System Admin |
| Email | admin@example.com |
| Role | ADMIN |

Enter User ID `1` to access the application.

---

## 10. Main Menu

```text
========================================
 ACCESS CONTROL & SECRETS GOVERNANCE
========================================

========== MAIN MENU ==========

1. User Management
2. View Role Permissions
3. Submit Access Request
4. Manage Access Requests
5. View Secrets Inventory
6. Add Secret Metadata
7. Secret Expiry Monitoring
8. Deactivate Secret Record
9. View Audit Logs
10. Logout
```

---

## 11. Concepts Used

- Classes and Objects
- Encapsulation
- Constructors
- Methods
- ArrayList
- Conditional Statements
- Loops
- Switch Statements
- Inheritance-ready object-oriented structure
- Role-Based Access Control
- Exception Handling
- Date and Time API

---

## 12. Advantages

- Simple and user-friendly console interface.
- Provides basic role-based access management.
- Prevents unauthorized access to restricted menu operations.
- Maintains records of important system activities.
- Monitors secret expiry dates.
- Does not require database installation.

---

## 13. Limitations

- Data is stored in memory and is lost when the application closes.
- Login is simulated using user IDs.
- No database connectivity.
- No graphical user interface.
- Does not store actual passwords, API keys, or confidential credentials.
- This is an educational simulation, not a production security system.

---

## 14. Future Enhancements

- Database integration using MySQL.
- Secure user authentication.
- Password hashing.
- Graphical user interface using Java Swing.
- File-based data persistence.
- More detailed permission management.
- Secret rotation reminders.
- Exportable audit reports.

---

## 15. Conclusion

The Access Control & Secrets Governance System demonstrates the basic concepts of user management, role-based access control, permission management, access requests, and secrets governance using Java.

The project helps understand Object-Oriented Programming, collections, conditional statements, and modular application development.

It provides a foundation for understanding how access control and secrets governance systems work in real-world applications.

---

**Project Type:** College Mini Project

**Programming Language:** Java

**Application Type:** Console-Based

**Database:** Not Used
