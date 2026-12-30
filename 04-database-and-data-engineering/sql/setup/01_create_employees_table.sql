-- Drop tables
drop table departments;
drop table employees;
drop table projects;
drop table employee_projects;
drop table employee_bonus;

-- 1. Departments
CREATE TABLE departments (
    dept_id NUMBER PRIMARY KEY,
    dept_name VARCHAR2(50) NOT NULL
);

-- 2. Employees
CREATE TABLE employees (
    employee_id NUMBER PRIMARY KEY,
    first_name VARCHAR2(50) NOT NULL,
    last_name VARCHAR2(50),
    salary NUMBER(10, 2),
    department_id NUMBER,
    manager_id NUMBER,
    hire_date DATE,

    CONSTRAINT fk_emp_dept
        FOREIGN KEY (department_id)
        REFERENCES departments(dept_id),

    CONSTRAINT fk_emp_manager
        FOREIGN KEY (manager_id)
        REFERENCES employees(employee_id)
);

-- 3. Projects
CREATE TABLE projects (
    project_id NUMBER PRIMARY KEY,
    project_name VARCHAR2(100) NOT NULL
);

-- 4. Employee-Project mapping
CREATE TABLE employee_projects (
    employee_id NUMBER,
    project_id NUMBER,
    hours_worked NUMBER,

    PRIMARY KEY (employee_id, project_id),

    FOREIGN KEY (employee_id)
        REFERENCES employees(employee_id),

    FOREIGN KEY (project_id)
        REFERENCES projects(project_id)
);

-- 4. Employee Bonus
CREATE TABLE employee_bonus (
    employee_id NUMBER PRIMARY KEY,
    bonus NUMBER(10, 2),

    CONSTRAINT fk_bonus_employee
        FOREIGN KEY (employee_id)
        REFERENCES employees(employee_id)
);