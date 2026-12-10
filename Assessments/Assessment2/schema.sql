
-- ============================================
-- ASSESSMENT 2
-- Online Course Enrollment and Analytics System
-- File: schema.sql
-- ============================================

CREATE DATABASE IF NOT EXISTS course_enrollment_db;

USE course_enrollment_db;

-- Drop existing tables in dependency order
DROP VIEW IF EXISTS StudentCoursePaymentView;

DROP TABLE IF EXISTS Payment;
DROP TABLE IF EXISTS Enrollment;
DROP TABLE IF EXISTS Course;
DROP TABLE IF EXISTS Student;

-- 1. Student Table
CREATE TABLE Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    admission_date DATE NOT NULL
) ENGINE = InnoDB;

-- 2. Course Table
CREATE TABLE Course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    course_fee DECIMAL(10,2) NOT NULL,
    CHECK (course_fee >= 0)
) ENGINE = InnoDB;

-- 3. Enrollment Table
CREATE TABLE Enrollment (
    enrollment_id INT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date DATE NOT NULL,
    status VARCHAR(20) NOT NULL,

    FOREIGN KEY (student_id)
        REFERENCES Student(student_id),

    FOREIGN KEY (course_id)
        REFERENCES Course(course_id),

    CHECK (status IN ('Enrolled', 'Completed', 'Cancelled'))
) ENGINE = InnoDB;

-- 4. Payment Table
CREATE TABLE Payment (
    payment_id INT PRIMARY KEY,
    enrollment_id INT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    payment_date DATE,
    payment_status VARCHAR(20) NOT NULL,

    FOREIGN KEY (enrollment_id)
        REFERENCES Enrollment(enrollment_id),

    CHECK (amount >= 0),

    CHECK (
        payment_status IN ('Paid', 'Pending', 'Failed')
    )
) ENGINE = InnoDB;

-- Verify table creation
SHOW TABLES;
