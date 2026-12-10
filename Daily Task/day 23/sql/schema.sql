
CREATE DATABASE company_db;

USE company_db;

CREATE TABLE employees (
    id INT PRIMARY KEY,
    name VARCHAR(50),
    department VARCHAR(50),
    salary DECIMAL(10,2)
);

INSERT INTO employees VALUES
(1, 'Arun', 'IT', 45000),
(2, 'Priya', 'HR', 30000),
(3, 'Kavin', 'IT', 55000),
(4, 'Divya', 'HR', 40000),
(5, 'Ravi', 'Sales', 25000);
