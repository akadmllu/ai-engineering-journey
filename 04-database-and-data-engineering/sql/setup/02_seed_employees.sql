
-- Departments
INSERT INTO departments VALUES (10, 'Engineering');
INSERT INTO departments VALUES (20, 'HR');
INSERT INTO departments VALUES (30, 'Sales');
INSERT INTO departments VALUES (40, 'Finance');
INSERT INTO departments VALUES (50, 'Legal');

-- Employees
INSERT INTO employees VALUES
(1, 'Alice', 'Smith', 120000, 10, NULL, DATE '2022-01-10');

INSERT INTO employees VALUES
(2, 'Bob', 'Jones', 90000, 10, 1, DATE '2022-03-15');

INSERT INTO employees VALUES
(3, 'Carol', 'Brown', 90000, 20, 1, DATE '2022-05-20');

INSERT INTO employees VALUES
(4, 'David', 'Wilson', 75000, 20, 3, DATE '2023-01-10');

INSERT INTO employees VALUES
(5, 'Eva', 'Taylor', 60000, 30, 1, DATE '2023-02-15');

INSERT INTO employees VALUES
(6, 'Frank', 'Thomas', 60000, 30, 5, DATE '2023-04-01');

INSERT INTO employees VALUES
(7, 'Grace', 'Martin', 50000, NULL, 2, DATE '2023-06-10');

INSERT INTO employees VALUES
(8, 'Henry', 'Clark', 120000, 10, 1, DATE '2023-08-20');

INSERT INTO employees VALUES
(9, 'Irene', 'Lewis', 85000, 40, 1, DATE '2024-01-05');

INSERT INTO employees VALUES
(10, 'Jack', 'Walker', 45000, 20, 3, DATE '2024-03-12');

-- Projects
INSERT INTO projects VALUES (101, 'Payment Gateway');
INSERT INTO projects VALUES (102, 'CRM Platform');
INSERT INTO projects VALUES (103, 'AI Assistant');
INSERT INTO projects VALUES (104, 'Data Migration');

-- Employee-Project mapping
INSERT INTO employee_projects VALUES (1, 101, 120);
INSERT INTO employee_projects VALUES (2, 101, 80);
INSERT INTO employee_projects VALUES (2, 102, 40);
INSERT INTO employee_projects VALUES (3, 102, 100);
INSERT INTO employee_projects VALUES (4, 103, 90);
INSERT INTO employee_projects VALUES (5, 103, 70);
INSERT INTO employee_projects VALUES (6, 104, 110);
INSERT INTO employee_projects VALUES (8, 101, 60);
INSERT INTO employee_projects VALUES (9, 104, 50);

--Employee Bonus
INSERT INTO employee_bonus VALUES (1, 10000);
INSERT INTO employee_bonus VALUES (2, NULL);
INSERT INTO employee_bonus VALUES (3, 15000);
INSERT INTO employee_bonus VALUES (4, NULL);

COMMIT;
