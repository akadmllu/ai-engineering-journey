
/*
===============================================================================
MANGA SQL | 01 - SELECT, WHERE AND ORDER BY
Oracle AI Database 26ai Free | Status: IN PROGRESS

TABLES:
EMPLOYEES(employee_id, first_name, last_name, salary, department_id,
          manager_id, hire_date)
DEPARTMENTS(dept_id, dept_name)

Department IDs: 10 Engineering, 20 HR, 30 Sales, 40 Finance, 50 Legal.
Grace (employee_id 7) has NULL department_id.

LEARNING OBJECTIVES
- Retrieve columns and calculated values using SELECT.
- Filter records using WHERE and comparison operators.
- Combine conditions using AND / OR.
- Understand operator precedence and parentheses.
- Use IN, NOT IN, BETWEEN and NOT BETWEEN.
- Sort records using ORDER BY.
- Understand logical query processing and alias visibility.
===============================================================================
*/


-- 1. SELECT: retrieve all columns or specific columns.

SELECT *
FROM employees;

SELECT employee_id, first_name, last_name, salary
FROM employees;


-- 2. Calculated columns and aliases.
-- Assumption: salary is monthly.

SELECT employee_id, first_name, salary,
       salary * 12 AS annual_salary
FROM employees
ORDER BY employee_id;


-- 3. WHERE: comparison operators.
-- Operators: =, <>, !=, >, <, >=, <=

-- Employees earning more than 100000.
SELECT employee_id, first_name, salary
FROM employees
WHERE salary > 100000;

-- Engineering employees.
SELECT employee_id, first_name, salary
FROM employees
WHERE department_id = 10;

-- Salary not equal to 90000.
SELECT employee_id, first_name, salary
FROM employees
WHERE salary <> 90000;

-- Employees hired on or after 1 January 2023.
SELECT employee_id, first_name, hire_date
FROM employees
WHERE hire_date >= DATE '2023-01-01';


-- 4. AND / OR: combine multiple conditions.

-- AND: all conditions must be TRUE.
-- Expected: Alice and Henry.
SELECT employee_id, first_name, salary
FROM employees
WHERE department_id = 10
  AND salary > 100000;

-- OR: at least one condition must be TRUE.
SELECT employee_id, first_name, department_id, salary
FROM employees
WHERE department_id = 10
   OR salary > 110000;


/*
IMPORTANT: OPERATOR PRECEDENCE

AND has higher precedence than OR.

A OR B AND C
is interpreted as:
A OR (B AND C)

Use parentheses to explicitly control logical grouping.
*/

-- Without parentheses: department 10 OR (department 30 AND salary > 100000).
SELECT employee_id, first_name, department_id, salary
FROM employees
WHERE department_id = 10
   OR department_id = 30
  AND salary > 100000;

-- With parentheses: (department 10 OR department 30) AND salary > 100000.
SELECT employee_id, first_name, department_id, salary
FROM employees
WHERE (department_id = 10 OR department_id = 30)
  AND salary > 100000;


-- 5. IN / NOT IN.
-- IN is a concise alternative to multiple equality conditions using OR.

SELECT employee_id, first_name, department_id
FROM employees
WHERE department_id IN (10, 30);

-- Equivalent to department_id = 10 OR department_id = 30.

SELECT employee_id, first_name, department_id
FROM employees
WHERE department_id NOT IN (10, 30);

/*
IMPORTANT:
- IN checks whether a value matches any value in a list.
- NOT IN excludes the specified values.
- NULL in a NOT IN list can cause comparisons to evaluate UNKNOWN.
- Rows with NULL department_id also do not pass NOT IN (10, 30).
*/


-- 6. BETWEEN / NOT BETWEEN.
-- BETWEEN includes both lower and upper boundaries.

SELECT employee_id, first_name, salary
FROM employees
WHERE salary BETWEEN 60000 AND 90000;

-- Equivalent to salary >= 60000 AND salary <= 90000.

SELECT employee_id, first_name, salary
FROM employees
WHERE salary NOT BETWEEN 60000 AND 90000;


/*
7. NULL COMPARISON

Incorrect: department_id = NULL
Correct:   department_id IS NULL

SQL uses three-valued logic: TRUE, FALSE and UNKNOWN.
WHERE retains only rows for which the condition is TRUE.
*/

-- Employees without a department.
SELECT employee_id, first_name, department_id
FROM employees
WHERE department_id IS NULL;

-- Employees with a department.
SELECT employee_id, first_name, department_id
FROM employees
WHERE department_id IS NOT NULL;

-- Detailed NULL handling is covered in 03_null_handling.sql.


-- 8. ORDER BY: sorting records.

-- DESC: highest salary first.
SELECT employee_id, first_name, salary
FROM employees
ORDER BY salary DESC;

-- ASC: lowest salary first.
SELECT employee_id, first_name, salary
FROM employees
ORDER BY salary ASC;

-- Multiple-column sorting.
SELECT employee_id, first_name, department_id, salary
FROM employees
ORDER BY department_id ASC, salary DESC, employee_id ASC;

/*
IMPORTANT:
- ASC is the default sorting order.
- Multiple ORDER BY columns are applied hierarchically.
- Add a tie-breaker such as employee_id for deterministic ordering.
- Without ORDER BY, row ordering is not guaranteed.
- ORDER BY can reference a column not included in SELECT.
*/


-- 9. JOIN INTRODUCTION.
-- Department name is stored in DEPARTMENTS, not EMPLOYEES.
-- Detailed JOIN concepts are covered separately.

SELECT e.employee_id, e.first_name, d.dept_name, e.salary
FROM employees e
JOIN departments d ON d.dept_id = e.department_id
WHERE d.dept_name = 'Engineering'
ORDER BY e.employee_id;


/*
===============================================================================
10. LOGICAL QUERY PROCESSING ORDER
===============================================================================

For basic queries:

1. FROM
2. WHERE
3. SELECT
4. ORDER BY

This is the logical processing order, not necessarily Oracle's
physical execution sequence. The optimizer can transform operations.

SELECT ALIAS VISIBILITY:

A SELECT alias generally cannot be referenced in WHERE in the
same query block because WHERE is logically processed before SELECT.

Incorrect:
SELECT first_name, salary * 12 AS annual_salary
FROM employees
WHERE annual_salary > 1000000;

Solution 1: Repeat the expression.

SELECT first_name, salary * 12 AS annual_salary
FROM employees
WHERE salary * 12 > 1000000;

Solution 2: Use a subquery.

SELECT *
FROM (
    SELECT first_name, salary * 12 AS annual_salary
    FROM employees
)
WHERE annual_salary > 1000000;

ORDER BY can reference a SELECT-list alias.

We will expand the logical processing sequence when learning
GROUP BY, HAVING, DISTINCT and row limiting.
===============================================================================
*/


/*
===============================================================================
11. PRACTICAL EXERCISES
===============================================================================

BASIC: */
-- 1. Display employee_id, first_name, last_name and salary.
SELECT employee_id, first_name, last_name, salary
FROM employees;

--2. Display first_name and annual salary (salary * 12).
SELECT first_name, salary * 12 AS annual_salary
FROM employees;

--3. Find employees earning more than 80000.
SELECT employee_id, first_name, last_name, salary
FROM employees
WHERE salary > 80000;

--4. Find employees belonging to department 20.
SELECT employee_id, first_name, last_name, salary
FROM employees
WHERE department_id = 20;

--5. Find employees hired on or after 1 January 2023.
SELECT employee_id, first_name, last_name, salary
FROM employees
WHERE hire_date >= TO_DATE('01-01-2023','DD-MM-YYYY');

--6. Find salaries between 60000 and 90000 using comparison operators.
SELECT employee_id, first_name, last_name, salary
FROM employees
WHERE salary >= 60000 AND salary <= 90000;

/*
INTERMEDIATE:
7. Find Engineering employees earning more than 100000.
8. Find Engineering OR Sales employees.
9. Find Engineering or Sales employees earning more than 60000.
10. Write A OR B AND C and explain its interpretation.
11. Rewrite the previous condition using parentheses.
12. Find employees in departments 10, 30 and 40 earning between
    60000 and 120000 inclusive, excluding NULL departments.
13. Sort by department_id ascending and salary descending.
14. Display first_name only, sorted by hire_date.
15. Display employee name and department name for Engineering.

ADVANCED:
16. Find Engineering or Sales employees whose salary is either
    greater than 100000 or less than 70000.
17. Find employees outside departments 10 and 30.
    Explain how NULL department_id behaves.
18. Write a query using a calculated alias and explain why it
    cannot generally be used in WHERE in the same query block.
19. Rewrite that query using a subquery.
20. Write a query with multiple ORDER BY columns and explain
    how tie-breaking works.


===============================================================================
12. INTERVIEW QUESTIONS
===============================================================================

1. Why is SELECT * generally avoided in production?
2. What is the difference between WHERE and HAVING?
3. Which has higher precedence: AND or OR?
4. What happens when a WHERE condition evaluates to UNKNOWN?
5. Why use IS NULL instead of = NULL?
6. Is BETWEEN inclusive or exclusive?
7. What is the difference between IN and multiple OR conditions?
8. Why can NOT IN behave unexpectedly with NULL?
9. Is row ordering guaranteed without ORDER BY?
10. Can ORDER BY reference a column not in SELECT?
11. Can a SELECT alias be referenced in WHERE? Why?
12. Logical query processing vs physical execution?
13. How would you make sorting deterministic when salaries tie?


===============================================================================
13. COMPLETION CRITERIA
===============================================================================

[ ] Correctly use SELECT, WHERE and comparison operators.
[ ] Understand AND / OR precedence and parentheses.
[ ] Correctly use IN, NOT IN, BETWEEN and NOT BETWEEN.
[ ] Understand NULL comparisons.
[ ] Correctly use ORDER BY and multiple sorting columns.
[ ] Understand logical query processing and alias visibility.
[ ] Execute practical queries successfully in Oracle.
[ ] Solve independent exercises.
[ ] Answer interview questions satisfactorily.


===============================================================================
STATUS: IN PROGRESS
NEXT: Complete remaining exercises, then DISTINCT
===============================================================================
*/
