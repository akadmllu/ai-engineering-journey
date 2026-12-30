
# SQL

## Learning Objectives

- Develop strong SQL fundamentals for MANGA-level backend interviews.
- Write efficient and readable SQL queries independently.
- Understand how relational databases process queries.
- Understand joins, aggregations, subqueries and window functions.
- Understand indexes, query optimization and execution plans.
- Understand transactions, concurrency, locks and isolation levels.
- Gain practical Oracle SQL experience.
- Connect SQL knowledge with Java, JDBC, JPA and Hibernate.

## Prerequisites

- Basic understanding of relational databases.
- Basic understanding of tables, rows and columns.
- Oracle Database 26ai Free installed locally.
- SQL Developer Extension for VS Code configured.
- Practice database: FREEPDB1.
- Practice user: MANGA_SQL.
- Sample tables: EMPLOYEES and additional tables as required.

## Topics

### 1. SQL Fundamentals

- [x] SELECT
- [x] WHERE
- [x] ORDER BY
- [x] Comparison operators
- [x] AND and OR
- [x] Operator precedence
- [x] Parentheses in conditions
- [x] DISTINCT
- [ ] NULL and NULL handling
- [ ] IS NULL and IS NOT NULL
- [ ] IN and NOT IN
- [ ] BETWEEN
- [ ] LIKE and wildcards
- [ ] Column and table aliases
- [ ] SQL expressions and calculated columns
- [ ] FETCH FIRST and row limiting
- [ ] Logical query processing order

### 2. SQL Functions

- [ ] Aggregate functions: COUNT, SUM, AVG, MIN, MAX
- [ ] String functions
- [ ] Numeric functions
- [ ] Date and time functions
- [ ] Conversion functions
- [ ] NULL handling functions: NVL, NVL2, COALESCE, NULLIF
- [ ] CASE expressions

### 3. Aggregation and Grouping

- [ ] GROUP BY
- [ ] HAVING
- [ ] WHERE vs HAVING
- [ ] Grouping multiple columns
- [ ] Conditional aggregation
- [ ] ROLLUP and CUBE
- [ ] GROUPING SETS

### 4. SQL Joins

- [ ] INNER JOIN
- [ ] LEFT JOIN
- [ ] RIGHT JOIN
- [ ] FULL OUTER JOIN
- [ ] CROSS JOIN
- [ ] SELF JOIN
- [ ] Joining multiple tables
- [ ] Joins vs subqueries
- [ ] Join performance considerations

### 5. Subqueries and CTEs

- [ ] Single-row subqueries
- [ ] Multiple-row subqueries
- [ ] Correlated subqueries
- [ ] EXISTS and NOT EXISTS
- [ ] IN vs EXISTS
- [ ] ANY and ALL
- [ ] Common Table Expressions (CTE)
- [ ] Recursive CTEs
- [ ] Nested subqueries

### 6. Window Functions

- [ ] OVER clause
- [ ] PARTITION BY
- [ ] ORDER BY inside window functions
- [ ] ROW_NUMBER
- [ ] RANK
- [ ] DENSE_RANK
- [ ] LAG and LEAD
- [ ] FIRST_VALUE and LAST_VALUE
- [ ] Running totals
- [ ] Moving averages
- [ ] Window frames

### 7. Database Fundamentals

- [ ] Primary keys
- [ ] Foreign keys
- [ ] Unique constraints
- [ ] Check constraints
- [ ] NOT NULL constraints
- [ ] Normalization (1NF, 2NF, 3NF)
- [ ] Denormalization
- [ ] Relationships
- [ ] Database schema design

### 8. Indexing and Query Optimization

- [ ] Index fundamentals
- [ ] B-Tree indexes
- [ ] Composite indexes
- [ ] Unique indexes
- [ ] Function-based indexes
- [ ] Index selectivity
- [ ] Clustered vs non-clustered index concepts
- [ ] Execution plans
- [ ] EXPLAIN PLAN
- [ ] DBMS_XPLAN
- [ ] Full table scans
- [ ] Query optimization
- [ ] Indexing trade-offs

### 9. Transactions and Concurrency

- [ ] ACID properties
- [ ] COMMIT and ROLLBACK
- [ ] SAVEPOINT
- [ ] Transaction lifecycle
- [ ] Isolation levels
- [ ] Read consistency
- [ ] Row-level locking
- [ ] Table-level locking
- [ ] Deadlocks
- [ ] Optimistic vs pessimistic locking
- [ ] Oracle MVCC

### 10. Advanced SQL and Interview Problems

- [ ] Second-highest salary
- [ ] Nth-highest salary
- [ ] Highest salary per department
- [ ] Top N employees per department
- [ ] Find duplicate records
- [ ] Delete duplicate records
- [ ] Employees earning above department average
- [ ] Find missing records
- [ ] Find consecutive records
- [ ] Running totals
- [ ] Complex joins and aggregations
- [ ] Pagination queries

### 11. Oracle-Specific Concepts

- [ ] DUAL table
- [ ] ROWNUM
- [ ] Sequences
- [ ] Views and materialized views
- [ ] Synonyms
- [ ] Packages and stored procedures
- [ ] Triggers
- [ ] PL/SQL fundamentals
- [ ] Oracle execution plans
- [ ] Oracle-specific performance features

### 12. SQL with Java Backend

- [ ] JDBC fundamentals
- [ ] PreparedStatement
- [ ] Connection pooling
- [ ] JPA and Hibernate SQL generation
- [ ] N+1 query problem
- [ ] Lazy vs eager loading
- [ ] Spring transaction management
- [ ] Database transaction boundaries
- [ ] Pagination with JPA
- [ ] Production SQL troubleshooting

## Practical Exercises

- [x] Retrieve specific columns using SELECT.
- [x] Retrieve all columns using SELECT *.
- [x] Filter records using WHERE.
- [x] Sort records using ORDER BY.
- [x] Combine conditions using AND and OR.
- [x] Apply parentheses to complex conditions.
- [x] Retrieve unique values using DISTINCT.
- [ ] Practise NULL handling.
- [ ] Practise aggregate queries.
- [ ] Practise joins.
- [ ] Practise subqueries and CTEs.
- [ ] Practise window functions.
- [ ] Solve performance-oriented SQL exercises.
- [ ] Complete complex interview problems.

## Interview Questions

- [ ] SQL fundamentals interview questions.
- [ ] WHERE vs HAVING.
- [ ] DELETE vs TRUNCATE vs DROP.
- [ ] Primary key vs unique key.
- [ ] UNION vs UNION ALL.
- [ ] INNER JOIN vs LEFT JOIN.
- [ ] Subquery vs JOIN.
- [ ] IN vs EXISTS.
- [ ] RANK vs DENSE_RANK vs ROW_NUMBER.
- [ ] Index internals and performance.
- [ ] ACID and transaction isolation.
- [ ] Deadlocks and locking.
- [ ] Query optimization scenarios.
- [ ] Real-world database troubleshooting.

## Revision Notes

- SQL logical processing order:
  FROM -> WHERE -> SELECT -> ORDER BY
  (Expanded order will be covered as we learn more clauses.)

- AND has higher precedence than OR.
- Use parentheses to make complex conditions explicit.
- DISTINCT removes duplicate combinations of selected columns.
- ORDER BY can use columns that are not included in SELECT.
- NULL requires IS NULL / IS NOT NULL rather than = NULL.

## Completion Criteria

A topic is considered complete only when:

1. Conceptual understanding is demonstrated.
2. Internal working is understood where applicable.
3. Practical SQL queries are executed successfully.
4. Independent exercises are solved.
5. Interview-level questions are answered satisfactorily.
6. Mistakes and gaps are addressed through revision.

No topic should be marked complete merely because it has been explained.

## Progress

- Status: In Progress
- Current Phase: SQL Fundamentals
- Current Lesson: DISTINCT completed conceptually; NULL upcoming.
- Database: Oracle Database 26ai Free
- SQL Editor: VS Code - Oracle SQL Developer Extension
- Practice Schema: MANGA_SQL

### Demonstrated Progress

- SELECT: Understood and practised.
- WHERE: Understood and practised.
- ORDER BY: Understood and practised.
- AND / OR: Practised; needs further consolidation.
- Operator precedence: Understood; needs additional independent practice.
- DISTINCT: Conceptually understood; additional practical exercises pending.

### Next Session

- NULL and NULL handling.
- IS NULL and IS NOT NULL.
- NULL behaviour in comparisons and aggregate functions.
