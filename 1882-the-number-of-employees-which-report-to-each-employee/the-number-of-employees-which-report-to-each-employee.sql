# Write your MySQL query statement below
SELECT e.employee_id , e.name , COUNT(e1.reports_to) AS reports_count , ROUND(AVG(e1.age)) as average_age
FROM Employees e 
INNER JOIN Employees e1
on e.employee_id = e1.reports_to
GROUP BY e.employee_id , e.name
ORDER BY employee_id