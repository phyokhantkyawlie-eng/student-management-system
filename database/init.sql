CREATE DATABASE IF NOT EXISTS student_management
    CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE student_management;

CREATE TABLE students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE
);

INSERT INTO students (name, email) VALUES
    ('Alex Morgan', 'alex.morgan@example.com'),
    ('Jordan Lee', 'jordan.lee@example.com'),
    ('Taylor Kim', 'taylor.kim@example.com');
