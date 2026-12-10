
# AI Usage and Validation Log

## Day 23 – AI Integration (Modern Java + SQL)

### 1. Java Stream Pipelines

#### Pipeline 1: Filter Employees
- Requirement: Find employees earning above 30000.
- AI Output: Used filter() to check employee salary.
- Validation: Checked against the sample employee records.
- Expected Result: Arun, Kavin and Divya.
- Status: Manually verified.

#### Pipeline 2: Convert Names to Uppercase
- Requirement: Convert all employee names to uppercase.
- AI Output: Used map() and toUpperCase().
- Validation: Checked all five employee names.
- Expected Result: ARUN, PRIYA, KAVIN, DIVYA, RAVI.
- Status: Manually verified.

#### Pipeline 3: Average Salary
- Requirement: Calculate average salary by department.
- AI Output: Used groupingBy() and averagingDouble().
- Validation: Checked department totals and employee counts.
- Expected Result:
  - IT: 50000
  - HR: 35000
  - Sales: 25000
- Status: Manually verified.

### 2. Java AI Corrections

#### Correction 1
- Issue: Using the wrong collector can produce an incorrect result.
- Correction: Used Collectors.averagingDouble() to calculate average salary.

#### Correction 2
- Issue: Printing stream results without collecting them makes further reuse difficult.
- Correction: Used Collectors.toList() to store the filtered results.

### 3. SQL Reports

#### Report 1: High Salary Employees
- Requirement: Find employees earning above 30000.
- Query: SELECT with WHERE.
- Expected Result: Arun, Kavin and Divya.

#### Report 2: Average Salary
- Requirement: Calculate department-wise average salary.
- Query: GROUP BY with AVG().
- Expected Result:
  - IT: 50000
  - HR: 35000
  - Sales: 25000

#### Report 3: Department Average
- Requirement: Find departments with average salary above 30000.
- Query: GROUP BY with HAVING.
- Expected Result: IT and HR.

### 4. SQL AI Corrections

#### Correction 1
- Issue: Using WHERE to filter an aggregate result.
- Correction: Used HAVING AVG(salary) > 30000.

#### Correction 2
- Issue: Missing GROUP BY when calculating department-wise averages.
- Correction: Added GROUP BY department.

### 5. Validation Summary

- Java pipelines: 3
- SQL reports: 3
- Java corrections documented: 2
- SQL corrections documented: 2
- Validation method: Manual calculation using sample records.
- SQL execution: Not performed.
