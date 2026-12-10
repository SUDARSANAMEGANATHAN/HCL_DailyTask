
# Assessment 1 – Student Performance Analytics and Management System

## 1. Project Description

The Student Performance Analytics and Management System is a Java application developed to manage student academic records and analyze their performance.

It uses modern Java features such as Lambda Expressions, Functional Interfaces, Streams API, Optional, Collectors, Comparator and CompletableFuture.

## 2. Technologies Used

- Java 8+
- Java Collections Framework
- Functional Programming
- Streams API

## 3. Project Structure

```text
assessment1/
|
|-- Student.java
|-- StudentPerformanceAnalytics.java
|-- README.md
```

## 4. Features Implemented

1. Add and manage student records.
2. Display all student details.
3. Filter students scoring above 75%.
4. Calculate class average marks.
5. Identify the student with the highest total marks.
6. Group students by department.
7. Sort students based on total marks.
8. Handle unavailable student records using Optional.
9. Generate department-wise performance reports.
10. Generate reports asynchronously using CompletableFuture.

## 5. Java Concepts Used

| Concept | Purpose |
|---|---|
| Lambda Expressions | Simplify code |
| Predicate | Filter students |
| Streams API | Process student records |
| mapToDouble() | Convert marks into double values |
| average() | Calculate average marks |
| Optional | Handle missing records |
| Comparator | Sort student records |
| Collectors.groupingBy() | Group by department |
| CompletableFuture | Asynchronous report generation |
| Immutable Collections | Prevent list modifications |

## 6. Sample Data

The application contains 10 student records from three departments:

- CSE
- IT
- ECE

Each student has marks in three subjects.

## 7. How to Run

Open the terminal inside the assessment1 folder.

Compile:

```bash
javac Student.java StudentPerformanceAnalytics.java
```

Run:

```bash
java StudentPerformanceAnalytics
```

## 8. Expected Output

The application displays:

- All student records
- Students scoring above 75%
- Class average
- Topper details
- Department-wise student grouping
- Sorted student performance
- Student search result
- Asynchronous department performance report

## 9. Conclusion

This project demonstrates how modern Java features can be used to manage student records, process academic data efficiently and generate useful performance analytics.

## OUTPUT..

===== ALL STUDENT DETAILS =====
ID: 101 | Name: Arun | Department: CSE | Semester: 5 | Total Marks: 265.0 | Percentage: 88.33%
ID: 102 | Name: Priya | Department: IT | Semester: 5 | Total Marks: 236.0 | Percentage: 78.67%
ID: 103 | Name: Kavin | Department: CSE | Semester: 5 | Total Marks: 280.0 | Percentage: 93.33%
ID: 104 | Name: Divya | Department: ECE | Semester: 5 | Total Marks: 246.0 | Percentage: 82.00%
ID: 105 | Name: Ravi | Department: IT | Semester: 5 | Total Marks: 203.0 | Percentage: 67.67%
ID: 106 | Name: Meena | Department: ECE | Semester: 5 | Total Marks: 273.0 | Percentage: 91.00%
ID: 107 | Name: Vijay | Department: CSE | Semester: 5 | Total Marks: 216.0 | Percentage: 72.00%
ID: 108 | Name: Anu | Department: IT | Semester: 5 | Total Marks: 253.0 | Percentage: 84.33%
ID: 109 | Name: Surya | Department: ECE | Semester: 5 | Total Marks: 213.0 | Percentage: 71.00%
ID: 110 | Name: Nila | Department: CSE | Semester: 5 | Total Marks: 248.0 | Percentage: 82.67%

===== STUDENTS ABOVE 75% =====
ID: 101 | Name: Arun | Department: CSE | Semester: 5 | Total Marks: 265.0 | Percentage: 88.33%
ID: 102 | Name: Priya | Department: IT | Semester: 5 | Total Marks: 236.0 | Percentage: 78.67%
ID: 103 | Name: Kavin | Department: CSE | Semester: 5 | Total Marks: 280.0 | Percentage: 93.33%
ID: 104 | Name: Divya | Department: ECE | Semester: 5 | Total Marks: 246.0 | Percentage: 82.00%
ID: 106 | Name: Meena | Department: ECE | Semester: 5 | Total Marks: 273.0 | Percentage: 91.00%
ID: 108 | Name: Anu | Department: IT | Semester: 5 | Total Marks: 253.0 | Percentage: 84.33%
ID: 110 | Name: Nila | Department: CSE | Semester: 5 | Total Marks: 248.0 | Percentage: 82.67%

===== CLASS AVERAGE =====
Class Average: 81.10

===== TOPPER =====
Topper: ID: 103 | Name: Kavin | Department: CSE | Semester: 5 | Total Marks: 280.0 | Percentage: 93.33%

===== DEPARTMENT-WISE GROUPING =====

Department: CSE
ID: 101 | Name: Arun | Department: CSE | Semester: 5 | Total Marks: 265.0 | Percentage: 88.33%
ID: 103 | Name: Kavin | Department: CSE | Semester: 5 | Total Marks: 280.0 | Percentage: 93.33%
ID: 107 | Name: Vijay | Department: CSE | Semester: 5 | Total Marks: 216.0 | Percentage: 72.00%
ID: 110 | Name: Nila | Department: CSE | Semester: 5 | Total Marks: 248.0 | Percentage: 82.67%

Department: ECE
ID: 104 | Name: Divya | Department: ECE | Semester: 5 | Total Marks: 246.0 | Percentage: 82.00%
ID: 106 | Name: Meena | Department: ECE | Semester: 5 | Total Marks: 273.0 | Percentage: 91.00%
ID: 109 | Name: Surya | Department: ECE | Semester: 5 | Total Marks: 213.0 | Percentage: 71.00%

Department: IT
ID: 102 | Name: Priya | Department: IT | Semester: 5 | Total Marks: 236.0 | Percentage: 78.67%
ID: 105 | Name: Ravi | Department: IT | Semester: 5 | Total Marks: 203.0 | Percentage: 67.67%
ID: 108 | Name: Anu | Department: IT | Semester: 5 | Total Marks: 253.0 | Percentage: 84.33%

===== STUDENTS SORTED BY TOTAL MARKS =====
ID: 103 | Name: Kavin | Department: CSE | Semester: 5 | Total Marks: 280.0 | Percentage: 93.33%
ID: 106 | Name: Meena | Department: ECE | Semester: 5 | Total Marks: 273.0 | Percentage: 91.00%
ID: 101 | Name: Arun | Department: CSE | Semester: 5 | Total Marks: 265.0 | Percentage: 88.33%
ID: 108 | Name: Anu | Department: IT | Semester: 5 | Total Marks: 253.0 | Percentage: 84.33%
ID: 110 | Name: Nila | Department: CSE | Semester: 5 | Total Marks: 248.0 | Percentage: 82.67%
ID: 104 | Name: Divya | Department: ECE | Semester: 5 | Total Marks: 246.0 | Percentage: 82.00%
ID: 102 | Name: Priya | Department: IT | Semester: 5 | Total Marks: 236.0 | Percentage: 78.67%
ID: 107 | Name: Vijay | Department: CSE | Semester: 5 | Total Marks: 216.0 | Percentage: 72.00%
ID: 109 | Name: Surya | Department: ECE | Semester: 5 | Total Marks: 213.0 | Percentage: 71.00%
ID: 105 | Name: Ravi | Department: IT | Semester: 5 | Total Marks: 203.0 | Percentage: 67.67%

===== SEARCH STUDENT =====
Student not found!

===== DEPARTMENT PERFORMANCE REPORT =====

Department: CSE
Total Students: 4
Average Marks: 84.08
Highest Total Marks: 280.0
Students Above 75%: 3
------------------------

Department: ECE
Total Students: 3
Average Marks: 81.33
Highest Total Marks: 273.0
Students Above 75%: 2
------------------------

Department: IT
Total Students: 3
Average Marks: 76.89
Highest Total Marks: 253.0
Students Above 75%: 2
------------------------


===== PROGRAM COMPLETED =====
