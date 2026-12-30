-- LeetCode 177 : Nth highest salary

declare
    v_n number := 4;
    v_salary number;
begin
    select salary into v_salary
    from (
        select distinct salary,
          dense_rank()
          over(
              order by salary desc
          ) as salary_rank
     from employees 
    )
    where salary_rank = v_n;

    dbms_output.put_line('Nth higest salary:' || v_salary);
exception
    when no_data_found then dbms_output.put_line('Nth higest salary does not exist');
end;
/