
You can create custom functions in SQL that perform some process(es) and can return a value.

~~~sql
DELIMITER //
CREATE FUNCTION fn_SalaryBand(p_salary DECIMAL(10, 2))
RETURNS VARCHAR(10)
DETERMINISTIC
BEGIN
	RETURN CASE
		WHEN p_salary < 50000 THEN 'Low'
		WHEN p_salary < 70000 THEN 'Medium'
		ELSE 'High'
END //
DELIMITER ;

SELECT FirstName, Salary, fn_SalaryBand(Salary) AS Band
FROM Employees WHERE fn_SalaryBand(Salary) = 'High';
~~~
