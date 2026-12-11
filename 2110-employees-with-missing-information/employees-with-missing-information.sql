# Write your MySQL query statement below
(SELECT e.employee_id
FROM employees e
LEFT JOIN Salaries s
ON e.employee_id = s.employee_id
WHERE salary is null

union

SELECT s.employee_id
FROM salaries s
LEFT JOIN employees e
ON s.employee_id = e.employee_id
WHERE name is null
)
order by employee_id;
