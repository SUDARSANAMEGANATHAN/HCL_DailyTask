
USE company_db;

-- Report 1: Employees earning above 30000
SELECT name, salary
FROM employees
WHERE salary > 30000;


-- Report 2: Average salary by department
SELECT department, AVG(salary) AS average_salary
FROM employees
GROUP BY department;


-- Report 3: Departments having average salary above 30000
SELECT department, AVG(salary) AS average_salary
FROM employees
GROUP BY department
HAVING AVG(salary) > 30000;
