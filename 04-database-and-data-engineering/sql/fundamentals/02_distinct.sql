/*
===============================================================================
MANGA SQL | 02 - DISTINCT
Oracle AI Database 26ai Free | Status: IN PROGRESS

PRACTICE TABLES: EMPLOYEES, DEPARTMENTS

EMPLOYEES stores department_id; DEPARTMENTS stores dept_name.
===============================================================================

LEARNING OBJECTIVES
- Retrieve unique values with DISTINCT.
- Understand DISTINCT over multiple columns.
- Use COUNT(DISTINCT expression).
- Compare DISTINCT with GROUP BY.
- Understand NULL behaviour.
- Recognise Oracle SORT UNIQUE and HASH UNIQUE plan operations.
*/

-- 1. Unique department IDs assigned to employees.
-- NULL appears once because Grace has no department_id.
SELECT DISTINCT department_id
FROM employees
ORDER BY department_id;

-- Unique department names defined in the department master table.
-- This includes Legal even though it currently has no employees.
SELECT DISTINCT dept_name
FROM departments
ORDER BY dept_name;

-- Unique department names represented by employees.
-- Join is required because employee rows store only department_id.
SELECT DISTINCT d.dept_name
FROM employees e
JOIN departments d ON d.dept_id = e.department_id
ORDER BY d.dept_name;

-- 2. Multiple-column DISTINCT applies to the complete combination.
SELECT DISTINCT department_id, salary
FROM employees
ORDER BY department_id, salary;

/*
Expected distinct pairs in supplied data:
(10, 90000), (10, 120000),
(20, 45000), (20, 75000), (20, 90000),
(30, 60000), (40, 85000), (NULL, 50000)
There are 8 distinct pairs.
*/

-- 3. COUNT(DISTINCT expression) counts unique NON-NULL values.
SELECT COUNT(DISTINCT department_id) AS distinct_department_count
FROM employees;
-- Expected: 4 (10, 20, 30, 40; NULL is ignored).

SELECT COUNT(DISTINCT salary) AS distinct_salary_count
FROM employees;
-- Expected: 8.

-- 4. DISTINCT versus GROUP BY.
SELECT DISTINCT department_id
FROM employees
ORDER BY department_id;

SELECT department_id
FROM employees
GROUP BY department_id
ORDER BY department_id;

-- GROUP BY is especially useful with aggregate calculations.
SELECT department_id, COUNT(*) AS employee_count
FROM employees
GROUP BY department_id
ORDER BY department_id;

-- Include departments with zero employees using a LEFT JOIN.
-- COUNT(e.employee_id), not COUNT(*), gives zero for an unmatched department.
SELECT d.dept_id, d.dept_name, COUNT(e.employee_id) AS employee_count
FROM departments d
LEFT JOIN employees e ON e.department_id = d.dept_id
GROUP BY d.dept_id, d.dept_name
ORDER BY d.dept_id;

-- 5. Compare row count, non-NULL department count and distinct values.
SELECT
    COUNT(*) AS total_employees,
    COUNT(department_id) AS employees_with_department,
    COUNT(DISTINCT department_id) AS distinct_non_null_departments
FROM employees;
-- Expected: 10, 9, 4.

 /*
===============================================================================
ORACLE EXECUTION PLAN NOTES
===============================================================================
Oracle may eliminate duplicates using operations such as:
- SORT UNIQUE: sorting-based duplicate elimination.
- HASH UNIQUE: hash-based duplicate elimination.

The optimizer chooses a plan based on estimates, statistics, memory and
other factors. DISTINCT does not always mean a sort is performed.

Do not add DISTINCT merely to hide duplicate rows caused by an incorrect
join or predicate. First understand why the duplicates exist.
===============================================================================

PRACTICAL EXERCISES
1. Display unique department_id values.
2. Display unique department names from departments.
3. Display unique (department_id, salary) combinations.
4. Count distinct non-NULL department_id values.
5. Count distinct salary values.
6. Compare COUNT(*), COUNT(department_id) and COUNT(DISTINCT department_id).
7. Return unique department IDs using DISTINCT and GROUP BY.
8. Explain why multi-column DISTINCT evaluates the whole combination.
9. Count employees per department_id using GROUP BY.
10. Explain why Legal is absent from GROUP BY over employees but can appear
    when departments is the preserved table in a LEFT JOIN.
11. Explain SORT UNIQUE versus HASH UNIQUE.

INTERVIEW QUESTIONS
1. What does DISTINCT do? Does it modify table data?
2. How does DISTINCT work with multiple columns?
3. Does SELECT DISTINCT return NULL?
4. Does COUNT(DISTINCT column) count NULL?
5. DISTINCT vs GROUP BY?
6. Can GROUP BY be used without aggregate functions?
7. Why can DISTINCT hide a join problem?
8. Does Oracle always sort for DISTINCT?
9. What are SORT UNIQUE and HASH UNIQUE?

COMPLETION CRITERIA
[ ] Solve practical exercises independently.
[ ] Explain multi-column DISTINCT.
[ ] Explain COUNT(DISTINCT) and NULL.
[ ] Explain DISTINCT versus GROUP BY.
[ ] Answer interview questions satisfactorily.

STATUS: IN PROGRESS
NEXT: IN, NOT IN, BETWEEN AND NOT BETWEEN
===============================================================================
*/
