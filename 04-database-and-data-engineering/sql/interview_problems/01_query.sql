select *
  from departments;
select *
  from employees;
select *
  from projects;
select *
  from employee_projects;

select department_id,
       count(*) as employee_count,
       avg(salary) as average_salary
  from employees
 group by department_id;

select department_id,
       count(*) as employee_count,
       avg(salary) as average_salary
  from employees
 group by department_id
having count(*) > 1;

select count(*) as total_employees,
       count(department_id) as employees_with_department,
       count(*) - count(department_id) as employees_without_department
  from employees;

select count(distinct salary)
  from employees;

-- Find departments where the average salary is greater than ₹70,000.
select department_id,
       avg(salary) as average_salary
  from employees
 group by department_id
having avg(salary) > 70000;


select employee_id,
       first_name,
       salary,
       rank()
       over(
           order by salary desc
       ) as salary_rank
  from employees;

select employee_id,
       first_name,
       salary,
       row_number()
       over(
           order by salary desc
       ) as row_num,
       rank()
       over(
           order by salary desc
       ) as salary_rank,
       dense_rank()
       over(
           order by salary desc
       ) as dense_rank
  from employees;

select first_name,
       department_id,
       salary,
       rank()
       over(partition by department_id
            order by salary desc
       ) as dept_rank
  from employees;


--Leetcode 176 : Find the second-highest distinct salary.
select *
  from (
   select salary,
          dense_rank()
          over(
              order by salary desc
          ) as salary_rank
     from employees
)
 where salary_rank = 2;

 --Top 2 salaries per department

select department_id,
       salary
  from (
   select distinct department_id,
                   salary,
                   dense_rank()
                   over(partition by department_id
                        order by salary desc
                   ) dept_rk
     from employees
)
 where dept_rk <= 2;

-- LeetCode 178 — Rank Scores
select score,
       dense_rank()
       over(
           order by score desc
       ) as rank
  from scores;

select department_id,
       salary
  from (
   select distinct department_id,
                   salary,
                   dense_rank()
                   over(partition by department_id
                        order by salary desc
                   ) dept_rk
     from employees
)
 where dept_rk <= 2;


--  185. Department Top Three Salaries
select dept_name,
       first_name,
       salary
  from (
   select distinct d.dept_name,
                   e.first_name,
                   salary,
                   dense_rank()
                   over(partition by department_id
                        order by salary desc
                   ) dept_rk
     from employees e
    inner join departments d
   on e.department_id = d.dept_id
)
 where dept_rk <= 3;


--  Find employees whose salary is greater than the average salary of their own department.

with dept_avg as (
select department_id, avg(salary) dept_avg
from employees
group by department_id)
select e.employee_id, e.first_name, e.department_id, e.salary
from employees e 
inner join dept_avg da on e.department_id = da.department_id
where e.salary > da.dept_avg;

select e.employee_id, e.first_name, e.department_id, e.salary
from employees e
where e.salary > (select avg(e2.salary) 
from employees e2
where e.department_id = e2.department_id
);