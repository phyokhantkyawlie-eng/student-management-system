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

CREATE TABLE courses (
    id INT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(20) NOT NULL UNIQUE,
    title VARCHAR(100) NOT NULL,
    credits INT NOT NULL CHECK (credits BETWEEN 1 AND 6)
);

CREATE TABLE enrollments (
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    grade CHAR(1) CHARACTER SET ascii COLLATE ascii_bin,
    PRIMARY KEY (student_id, course_id),
    CONSTRAINT enrollment_student_fk FOREIGN KEY (student_id)
        REFERENCES students(id) ON DELETE CASCADE,
    CONSTRAINT enrollment_course_fk FOREIGN KEY (course_id)
        REFERENCES courses(id) ON DELETE RESTRICT,
    CONSTRAINT enrollment_grade_check CHECK (grade IN ('A', 'B', 'C', 'D', 'F'))
);

INSERT INTO courses (code, title, credits) VALUES
    ('CS101', 'Introduction to Programming', 4),
    ('CS205', 'Data Structures', 3),
    ('MATH120', 'Discrete Mathematics', 3),
    ('ENG110', 'College Writing', 3);

INSERT INTO enrollments (student_id, course_id, grade)
SELECT s.id, c.id, sample.grade
FROM (
    SELECT 'alex.morgan@example.com' AS email, 'CS101' AS code, 'A' AS grade
    UNION ALL SELECT 'alex.morgan@example.com', 'CS205', 'B'
    UNION ALL SELECT 'alex.morgan@example.com', 'MATH120', NULL
    UNION ALL SELECT 'jordan.lee@example.com', 'CS101', 'C'
) AS sample
JOIN students AS s ON s.email = sample.email
JOIN courses AS c ON c.code = sample.code;
