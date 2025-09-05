# Student Management System

A simple Java console application for managing student records using MySQL database.

## 🚀 Quick Setup

### Prerequisites
- Java 8 or later
- MySQL Server
- MySQL Connector/J JAR file

### Database Setup
1. Run the SQL commands from database_setup.sql in MySQL Workbench
2. Update password in DatabaseConnection.java

### Compile & Run
```bash
# Download mysql-connector-j-8.2.0.jar to project folder

# Windows
javac -cp "mysql-connector-j-8.2.0.jar;." *.java
java -cp "mysql-connector-j-8.2.0.jar;." StudentManagementSystem

# Linux/Mac  
javac -cp "mysql-connector-j-8.2.0.jar:." *.java
java -cp "mysql-connector-j-8.2.0.jar:." StudentManagementSystem