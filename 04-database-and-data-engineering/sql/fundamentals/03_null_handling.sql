/*
===============================================================================
MANGA SQL | 03 - NULL HANDLING
Oracle AI Database 26ai Free | Status: COMPLETE (revision recommended)

PRACTICE TABLES:
EMPLOYEES(employee_id, first_name, last_name, ...)
EMPLOYEE_BONUS(employee_id PRIMARY KEY REFERENCES employees, bonus)

BONUS DATA:
employee_id | bonus
1           | 10000
2           | NULL
3           | 15000
4           | NULL

Employees 5-10 have no row in EMPLOYEE_BONUS.

IMPORTANT DISTINCTION:
- A matching bonus row with bonus NULL: record exists, amount unknown.
- No matching bonus row: no bonus record exists for that employee.
These are different business states.
===============================================================================

LEARNING OBJECTIVES
- Understand NULL and three-valued logic.
- Distinguish NULL values from missing related rows.
- Use IS NULL and IS NOT NULL.
- Understand NULL in aggregates.
- Use NVL, COALESCE, NVL2 and NULLIF.
- Understand NULL versus zero.
- Prevent division by zero.
*/

-- 1. Inspect the bonus table.
SELECT * FROM employee_bonus ORDER BY employee_id;

-- Join bonus records to employee details.
SELECT e.employee_id, e.first_name, e.last_name, eb.bonus
FROM employees e
JOIN employee_bonus eb ON eb.employee_id = e.employee_id
ORDER BY e.employee_id;

-- LEFT JOIN preserves every employee, even without a bonus row.
SELECT e.employee_id, e.first_name, eb.employee_id AS bonus_record_employee_id,
       eb.bonus
FROM employees e
LEFT JOIN employee_bonus eb ON eb.employee_id = e.employee_id
ORDER BY e.employee_id;

/*
NULL represents a missing, unknown or unavailable value; it is not zero.
SQL conditions can evaluate to TRUE, FALSE or UNKNOWN.
NULL = 10 and NULL = NULL evaluate to UNKNOWN.
WHERE keeps only rows for which the condition is TRUE.

Oracle currently treats a zero-length string ('') as NULL.
A string containing a space (' ') is not the same as NULL.
*/

-- Incorrect: = NULL evaluates to UNKNOWN.
SELECT employee_id, bonus
FROM employee_bonus
WHERE bonus = NULL;
-- Expected: no rows.

-- Correct: rows exist, but bonus amount is unknown.
-- Expected: Bob and David.
SELECT e.employee_id, e.first_name, eb.bonus
FROM employees e
JOIN employee_bonus eb ON eb.employee_id = e.employee_id
WHERE eb.bonus IS NULL
ORDER BY e.employee_id;

-- Expected: Alice and Carol.
SELECT e.employee_id, e.first_name, eb.bonus
FROM employees e
JOIN employee_bonus eb ON eb.employee_id = e.employee_id
WHERE eb.bonus IS NOT NULL
ORDER BY e.employee_id;

-- 2. Aggregate behaviour over the four bonus records.
SELECT
    COUNT(*) AS bonus_records,
    COUNT(bonus) AS records_with_known_bonus,
    SUM(bonus) AS total_bonus,
    AVG(bonus) AS average_known_bonus,
    MIN(bonus) AS minimum_bonus,
    MAX(bonus) AS maximum_bonus
FROM employee_bonus;
-- Expected: 4, 2, 25000, 12500, 10000, 15000.

-- Conditional aggregation: count rows whose bonus is NULL.
SELECT
    COUNT(*) AS bonus_record_count,
    COUNT(bonus) AS known_bonus_count,
    COUNT(CASE WHEN bonus IS NULL THEN 1 END) AS null_bonus_count
FROM employee_bonus;
-- Expected: 4, 2, 2.

-- Employees without any matching bonus record: expected 6.
SELECT COUNT(*) AS employees_without_bonus_record
FROM employees e
LEFT JOIN employee_bonus eb ON eb.employee_id = e.employee_id
WHERE eb.employee_id IS NULL;

/*
COUNT(*) counts rows.
COUNT(column) counts non-NULL values.
SUM, AVG, MIN and MAX ignore NULL input values.
If all input values are NULL: COUNT(*) counts rows, COUNT(column) is zero,
and SUM/AVG/MIN/MAX return NULL.
*/

-- Demonstrate aggregates over all-NULL input without changing real tables.
WITH bonus_data (bonus) AS (
    SELECT CAST(NULL AS NUMBER) FROM dual
    UNION ALL SELECT CAST(NULL AS NUMBER) FROM dual
    UNION ALL SELECT CAST(NULL AS NUMBER) FROM dual
)
SELECT COUNT(*) AS row_count, COUNT(bonus) AS non_null_count,
       SUM(bonus) AS total_bonus, AVG(bonus) AS average_bonus
FROM bonus_data;
-- Expected: 3, 0, NULL, NULL.

-- 3. NVL(expression, replacement): exactly two arguments.
SELECT e.employee_id, e.first_name, eb.bonus,
       NVL(eb.bonus, 0) AS displayed_bonus
FROM employees e
JOIN employee_bonus eb ON eb.employee_id = e.employee_id
ORDER BY e.employee_id;

SELECT NVL(SUM(bonus), 0) AS total_bonus
FROM employee_bonus;

-- NVL(SUM(bonus), 0): aggregate first, then replace a NULL result.
-- SUM(NVL(bonus, 0)): replace each NULL input, then aggregate.
SELECT NVL(SUM(bonus), 0) AS nvl_after_sum,
       SUM(NVL(bonus, 0)) AS sum_after_nvl
FROM employee_bonus;

-- 4. COALESCE returns the first non-NULL expression (SQL standard).
SELECT COALESCE(NULL, NULL, 5000, 10000) AS result
FROM dual;
-- Expected: 5000.

-- Show every employee and distinguish missing amount/record for inspection.
SELECT e.employee_id, e.first_name,
       CASE
           WHEN eb.employee_id IS NULL THEN 'No bonus record'
           WHEN eb.bonus IS NULL THEN 'Bonus amount unknown'
           ELSE 'Bonus amount known'
       END AS bonus_record_status
FROM employees e
LEFT JOIN employee_bonus eb ON eb.employee_id = e.employee_id
ORDER BY e.employee_id;

-- 5. NVL2(expression, value_if_not_null, value_if_null).
SELECT e.employee_id, e.first_name, eb.bonus,
       NVL2(eb.bonus, 'Bonus amount known', 'Bonus amount unknown')
           AS bonus_status,
       NVL2(eb.bonus, eb.bonus * 0.10, 0) AS illustrative_incentive
FROM employees e
JOIN employee_bonus eb ON eb.employee_id = e.employee_id
ORDER BY e.employee_id;

-- 6. NULLIF(a, b) returns NULL when a = b; otherwise returns a.
SELECT NULLIF(100, 100) AS result_when_equal,
       NULLIF(100, 200) AS result_when_different
FROM dual;
-- Expected: NULL, 100.

-- Explicitly type a NULL literal when needed for datatype resolution.
SELECT NULLIF(CAST(NULL AS NUMBER), 10) AS result
FROM dual;

-- Prevent division by zero. A zero denominator becomes NULL.
SELECT 100 / NULLIF(0, 0) AS safe_result FROM dual;
SELECT 100 / NULLIF(5, 0) AS safe_result FROM dual;

-- 7. AVG(bonus) ignores NULL: (10000 + 15000) / 2 = 12500.
SELECT AVG(bonus) AS average_known_bonus
FROM employee_bonus;

-- AVG(NVL(bonus, 0)) treats NULL as zero:
-- (10000 + 0 + 15000 + 0) / 4 = 6250.
SELECT AVG(NVL(bonus, 0)) AS average_treating_null_as_zero
FROM employee_bonus;

/*
PRACTICAL EXERCISES
1. Find bonus records whose bonus is NULL.
2. Find bonus records whose bonus is NOT NULL.
3. Find employees with no row in EMPLOYEE_BONUS.
4. Display all employees and classify bonus status into:
   no record, record with NULL amount, known amount.
5. Return COUNT(*), COUNT(bonus), SUM(bonus) and AVG(bonus).
6. Return total bonus, displaying zero if SUM is NULL.
7. Display employee name and bonus status using NVL2.
8. Calculate an illustrative 10% incentive for known bonus amounts.
9. Demonstrate COALESCE with three candidate values.
10. Demonstrate NULLIF with equal and unequal values.
11. Prevent division by zero using NULLIF.
12. Explain AVG(bonus) versus AVG(NVL(bonus, 0)).
13. Explain why COUNT(*) from EMPLOYEE_BONUS is not the total employee count.
14. Explain how LEFT JOIN identifies employees without a bonus record.

INTERVIEW QUESTIONS
1. What is NULL? Explain three-valued logic.
2. Why does bonus = NULL not work?
3. COUNT(*) versus COUNT(column)?
4. How do SUM and AVG handle NULL?
5. What if every value passed to SUM is NULL?
6. NVL versus COALESCE versus NVL2?
7. What does NULLIF do?
8. How can NULLIF prevent division by zero?
9. AVG(column) versus AVG(NVL(column, 0))?
10. No matching bonus row versus a row with bonus NULL?
11. How can LEFT JOIN identify missing related records?

COMPLETION CRITERIA
[x] Core NULL concepts understood.
[x] Aggregate NULL behaviour understood.
[x] NVL, COALESCE, NVL2 and NULLIF understood.
[x] Combined scenario-based exercise completed.
[ ] New exercises distinguishing missing bonus rows from NULL amounts
    should be attempted as revision.

STATUS: COMPLETE
REVISION: Recommended for the updated relational design.
NEXT: IN, NOT IN, BETWEEN AND NOT BETWEEN
===============================================================================
