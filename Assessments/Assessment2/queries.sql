
-- ============================================
-- ASSESSMENT 2
-- Online Course Enrollment and Analytics System
-- File: queries.sql
-- ============================================

USE course_enrollment_db;

-- ============================================
-- PART 1: INSERT SAMPLE DATA
-- ============================================

-- 1. Insert 10 Students

INSERT INTO Student
(student_id, student_name, department, email, admission_date)
VALUES
(1, 'Arun', 'CSE', 'arun@gmail.com', '2024-06-10'),
(2, 'Priya', 'IT', 'priya@gmail.com', '2024-06-11'),
(3, 'Kavin', 'ECE', 'kavin@gmail.com', '2024-06-12'),
(4, 'Divya', 'CSE', 'divya@gmail.com', '2024-06-13'),
(5, 'Ravi', 'IT', 'ravi@gmail.com', '2024-06-14'),
(6, 'Meena', 'ECE', 'meena@gmail.com', '2024-06-15'),
(7, 'Vijay', 'CSE', 'vijay@gmail.com', '2024-06-16'),
(8, 'Anu', 'IT', 'anu@gmail.com', '2024-06-17'),
(9, 'Surya', 'ECE', 'surya@gmail.com', '2024-06-18'),
(10, 'Nila', 'CSE', 'nila@gmail.com', '2024-06-19');


-- 2. Insert 5 Courses

INSERT INTO Course
(course_id, course_name, category, course_fee)
VALUES
(101, 'Java Programming', 'Programming', 8000),
(102, 'Python Development', 'Programming', 12000),
(103, 'Database Management', 'Database', 6000),
(104, 'Web Development', 'Development', 15000),
(105, 'Data Analytics', 'Analytics', 20000);


-- 3. Insert 15 Enrollments

INSERT INTO Enrollment
(enrollment_id, student_id, course_id, enrollment_date, status)
VALUES
(1001, 1, 101, '2025-01-10', 'Enrolled'),
(1002, 1, 103, '2025-01-11', 'Completed'),
(1003, 2, 102, '2025-01-12', 'Enrolled'),
(1004, 2, 104, '2025-01-13', 'Completed'),
(1005, 3, 101, '2025-01-14', 'Enrolled'),
(1006, 3, 105, '2025-01-15', 'Enrolled'),
(1007, 4, 103, '2025-01-16', 'Completed'),
(1008, 4, 104, '2025-01-17', 'Enrolled'),
(1009, 5, 102, '2025-01-18', 'Enrolled'),
(1010, 5, 105, '2025-01-19', 'Completed'),
(1011, 6, 101, '2025-01-20', 'Enrolled'),
(1012, 7, 103, '2025-01-21', 'Completed'),
(1013, 8, 104, '2025-01-22', 'Enrolled'),
(1014, 9, 105, '2025-01-23', 'Enrolled'),
(1015, 10, 101, '2025-01-24', 'Completed');


-- 4. Insert 15 Payment Records

INSERT INTO Payment
(payment_id, enrollment_id, amount, payment_date, payment_status)
VALUES
(2001, 1001, 8000, '2025-01-10', 'Paid'),
(2002, 1002, 6000, '2025-01-11', 'Paid'),
(2003, 1003, 12000, NULL, 'Pending'),
(2004, 1004, 15000, '2025-01-13', 'Paid'),
(2005, 1005, 8000, NULL, 'Failed'),
(2006, 1006, 20000, '2025-01-15', 'Paid'),
(2007, 1007, 6000, '2025-01-16', 'Paid'),
(2008, 1008, 15000, NULL, 'Pending'),
(2009, 1009, 12000, NULL, 'Failed'),
(2010, 1010, 20000, '2025-01-19', 'Paid'),
(2011, 1011, 8000, '2025-01-20', 'Paid'),
(2012, 1012, 6000, NULL, 'Pending'),
(2013, 1013, 15000, '2025-01-22', 'Paid'),
(2014, 1014, 20000, NULL, 'Failed'),
(2015, 1015, 8000, '2025-01-24', 'Paid');


-- ============================================
-- PART 2: BASIC SQL QUERIES
-- ============================================

-- 5. Display students from CSE department

SELECT *
FROM Student
WHERE department = 'CSE';


-- 6. Display courses with fees between 5000 and 20000

SELECT *
FROM Course
WHERE course_fee BETWEEN 5000 AND 20000;


-- ============================================
-- PART 3: JOINS
-- ============================================

-- 7. Students enrolled in multiple courses

SELECT
    s.student_id,
    s.student_name,
    COUNT(DISTINCT e.course_id) AS total_courses
FROM Student s
INNER JOIN Enrollment e
    ON s.student_id = e.student_id
GROUP BY s.student_id, s.student_name
HAVING COUNT(DISTINCT e.course_id) > 1;


-- 8. Display all students including those
-- who have not enrolled in any course

SELECT
    s.student_id,
    s.student_name,
    e.course_id,
    e.enrollment_date
FROM Student s
LEFT JOIN Enrollment e
    ON s.student_id = e.student_id;


-- ============================================
-- PART 4: GROUP BY AND HAVING
-- ============================================

-- 9. Course-wise enrollment count

SELECT
    c.course_id,
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
LEFT JOIN Enrollment e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name;


-- 10. Display courses having more than 3 enrollments

SELECT
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
INNER JOIN Enrollment e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) > 3;


-- ============================================
-- PART 5: AGGREGATE FUNCTIONS
-- ============================================

-- 11. Calculate total successful payment revenue

SELECT
    SUM(amount) AS total_revenue
FROM Payment
WHERE payment_status = 'Paid';


-- ============================================
-- PART 6: VIEW
-- ============================================

-- 12. Create a view showing student, course,
-- enrollment date and payment status

CREATE VIEW StudentCoursePaymentView AS
SELECT
    s.student_name,
    c.course_name,
    e.enrollment_date,
    p.payment_status
FROM Student s
INNER JOIN Enrollment e
    ON s.student_id = e.student_id
INNER JOIN Course c
    ON e.course_id = c.course_id
LEFT JOIN Payment p
    ON e.enrollment_id = p.enrollment_id;


-- Display the view

SELECT *
FROM StudentCoursePaymentView;


-- ============================================
-- PART 7: INDEX
-- ============================================

-- 13. Create an index for faster student enrollment searches

CREATE INDEX idx_enrollment_student
ON Enrollment(student_id);


-- Verify the index

SHOW INDEX FROM Enrollment;


-- ============================================
-- PART 8: TRANSACTIONS
-- ============================================

-- 14. Demonstrate ROLLBACK
-- The temporary fee change will be cancelled.

START TRANSACTION;

UPDATE Course
SET course_fee = 8100
WHERE course_id = 101;

SELECT *
FROM Course
WHERE course_id = 101;

ROLLBACK;

-- Fee should return to 8000

SELECT *
FROM Course
WHERE course_id = 101;


-- 15. Demonstrate COMMIT
-- Save a temporary fee change.

START TRANSACTION;

UPDATE Course
SET course_fee = 8100
WHERE course_id = 101;

COMMIT;

-- Fee should now be 8100

SELECT *
FROM Course
WHERE course_id = 101;


-- Restore the original fee after demonstration

START TRANSACTION;

UPDATE Course
SET course_fee = 8000
WHERE course_id = 101;

COMMIT;


-- ============================================
-- PART 9: PAYMENT ANALYSIS
-- ============================================

-- 16. Find students who have enrolled but
-- have not completed payment

SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    p.payment_status
FROM Student s
INNER JOIN Enrollment e
    ON s.student_id = e.student_id
INNER JOIN Course c
    ON e.course_id = c.course_id
LEFT JOIN Payment p
    ON e.enrollment_id = p.enrollment_id
WHERE p.payment_status IS NULL
   OR p.payment_status <> 'Paid';


-- ============================================
-- PART 10: FINAL VERIFICATION
-- ============================================

-- Check total students

SELECT COUNT(*) AS total_students
FROM Student;

-- Check total courses

SELECT COUNT(*) AS total_courses
FROM Course;

-- Check total enrollments

SELECT COUNT(*) AS total_enrollments
FROM Enrollment;

-- Check total payment records

SELECT COUNT(*) AS total_payments
FROM Payment;
