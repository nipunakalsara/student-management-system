### database_setup.sql
```sql
-- Student Management System - Database Setup
-- Run these commands in MySQL Workbench

-- Create database
CREATE DATABASE IF NOT EXISTS studentdb;
USE studentdb;

-- Create students table
CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL,
    age INT NOT NULL CHECK (age BETWEEN 1 AND 149),
    course VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Insert sample data
INSERT INTO students (name, email, age, course) VALUES
('John Doe', 'john.doe@email.com', 20, 'Computer Science'),
('Jane Smith', 'jane.smith@email.com', 22, 'Mathematics'),
('Bob Johnson', 'bob.johnson@email.com', 19, 'Physics'),
('Alice Brown', 'alice.brown@email.com', 21, 'Chemistry'),
('Charlie Wilson', 'charlie.wilson@email.com', 23, 'Engineering');

-- Verify setup
SELECT * FROM students;
DESCRIBE students;