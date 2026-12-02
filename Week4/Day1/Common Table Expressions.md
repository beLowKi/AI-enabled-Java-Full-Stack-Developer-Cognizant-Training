
CTE are effectively a named, readable subquery.

~~~sql
WITH DeptAvg AS (
	SELECT DepartmentID, AVG(Salary) AS AvgSal
	FROM Employees
	GROUP BY DepartmentID
)
SELECT e.FirstName, e.Salary, d.AvgSal
FROM Employees e
JOIN DeptAvg d
	ON e.DepartmentID = d.DepartmentID
WHERE e.Salary > d.AvgSal;
~~~
