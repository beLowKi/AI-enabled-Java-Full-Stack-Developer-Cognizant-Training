
Fifty progressive hands-on labs for MySQL 8. Use a disposable practice database. Labs 1–40 use SQL; labs 41–50 cover database operations and JDBC integration.

## Working assumptions

- Use the disposable `sql_practice` database created in Lab 1. Re-create the table structures from the training curriculum there rather than modifying the curriculum's `wipro` database.
- The core `Employees` table has `EmployeeID`, `FirstName`, `LastName`, `Salary`, `HireDate`, and nullable `DepartmentID`. The `Department` table has `DepartmentID`, `DepartmentName`, and `Location`.
- Some later labs need optional curriculum columns or tables such as `ManagerID`, `Project`, `EmployeeProject`, `SalaryAudit`, and order tables. Add them in your own practice database if they do not exist.
- Write queries in MySQL 8 syntax. Use explicit columns instead of `SELECT *` in final results and include a deterministic ORDER BY when row order matters.
- Before changing or deleting data, preview affected rows. Use a transaction and verify the outcome before committing. Do not run destructive DDL against a database containing data you need.

## Beginner: database objects and basic queries

1. **Inspect the database.** Create or select a disposable database named `sql_practice`. List its tables and describe `Employees` and `Department`.
2. **Create a department table.** Define `Department` with an auto-increment primary key, required unique department name, and optional location. Inspect the resulting definition.
3. **Create an employee table.** Define an `Employees` table with an integer primary key, first and last names, a DECIMAL salary, hire date, and optional department ID.
4. **Add relational constraints.** Add a foreign key from `Employees.DepartmentID` to `Department.DepartmentID`. Choose and explain a suitable ON DELETE action.
5. **Add data validation.** Add constraints requiring a nonnegative salary and a valid employment status from a short allowed set. Test valid and invalid inserts in a disposable table.
6. **Insert rows safely.** Insert at least three departments and six employees using explicit column lists. Include one employee with no department and one with a NULL last name if the schema permits it.
7. **Select and alias columns.** Return employee IDs and names with readable output aliases. Sort by last name and then first name.
8. **Filter with comparisons.** Find employees earning above a chosen salary threshold. Return only ID, name, and salary.
9. **Practice predicates.** Use BETWEEN, IN, LIKE, AND, OR, and NOT to answer several employee-filtering questions. Verify how `%` and `_` behave in LIKE.
10. **Handle NULL values.** Find employees with and without departments and employees whose last name is unknown. Show why `= NULL` does not work.

## Beginner to intermediate: DML and relational queries

11. **Update transactionally.** Preview the employees in one department, apply a 5% raise to only those rows inside a transaction, verify the new salaries, then roll back.
12. **Delete selected rows safely.** In a transaction, remove only practice employees with a NULL hire date. Verify the affected count and roll back.
13. **Compare deletion commands.** On a disposable scratch table, demonstrate the effects of DELETE, TRUNCATE, and DROP. Record which commands leave the table definition behind.
14. **Capture generated keys.** Insert a department without specifying its ID and retrieve the generated key with `LAST_INSERT_ID()` in the same session.
15. **Insert from a query.** Copy qualifying employees into a separate practice table with `INSERT INTO ... SELECT`. Confirm the source rows remain unchanged.
16. **Perform an upsert.** Insert an employee keyed by ID; if that ID already exists, update salary and department. Test both the new-row and duplicate-key paths.
17. **Join employees to departments.** Show every employee and department name using INNER JOIN, then LEFT JOIN. Identify the rows that differ.
18. **Include empty departments.** Return every department and its employee count, including departments with no matches. Use COUNT on a non-NULL employee key.
19. **Model management.** Add a nullable ManagerID referencing Employees.EmployeeID. Use a self join to show each employee and manager, retaining employees without a manager.
20. **Explore join types.** Build a small test dataset and demonstrate a CROSS JOIN. Write a MySQL-compatible FULL OUTER JOIN emulation that preserves unmatched rows from both inputs.

## Intermediate: grouping, functions, and subqueries

21. **Summarize payroll.** Group employees by department and calculate headcount, total payroll, average, minimum, and maximum salary.
22. **Filter aggregate results.** Find departments with at least three employees and average salary over a chosen threshold. Use both WHERE and HAVING for their respective purposes.
23. **Sort and page results.** Return the second page of employees with five rows per page. Use a unique tie-breaker in ORDER BY.
24. **Remove duplicates.** List distinct department IDs and add a readable label for employees who are unassigned.
25. **Classify with CASE.** Assign salary bands such as Low, Medium, and High. Include a separate result for unknown salary.
26. **Clean up nullable names.** Build a full name that handles a NULL last name and compare CONCAT, CONCAT_WS, and COALESCE behavior.
27. **Apply string and numeric functions.** Produce uppercase surnames, first-name initials, padded IDs, annual-to-monthly salary, and rounded values.
28. **Analyze hire dates.** Group hires by year and month. Also calculate months of service and a six-month review date.
29. **Find above-average earners.** Use a scalar subquery to return employees earning more than the company average.
30. **Compare against department average.** Write both a correlated-subquery solution and a CTE solution for employees whose salaries exceed their department average.

## Advanced: set logic, windows, and database objects

31. **Find departments without employees.** Solve this with NOT EXISTS and with a LEFT JOIN anti-join. Explain why NOT IN can be unsafe when NULL is present.
32. **Compare subquery quantifiers.** Find salaries greater than ANY and greater than ALL salaries in a selected department. Test the behavior when that department has no employees.
33. **Combine two entity sets.** Return employee and contractor names with a source label. Compare UNION with UNION ALL and identify duplicate behavior.
34. **Find the second-highest salary.** Return the second-highest distinct salary using a subquery and a window function. Preserve ties at that salary.
35. **Rank salaries.** Add ROW_NUMBER, RANK, and DENSE_RANK across the company and inspect the output when salaries tie.
36. **Rank by department.** Return each employee's rank within their department and the top two salary ranks, preserving ties.
37. **Calculate a running total.** Produce a cumulative payroll ordered by hire date and employee ID. Then calculate a three-row moving average.
38. **Compare adjacent rows.** Use LAG and LEAD to show prior and next hire dates or salaries within each department.
39. **Traverse management hierarchy.** Use a recursive CTE to list all reports below a chosen manager with hierarchy depth. Add a cycle-safe strategy or explain the limits of the sample data.
40. **Use a view and CTE.** Create a view exposing employee name, department, and salary without unrelated columns. Create a high-earner view with CHECK OPTION and test an update that violates its predicate.
41. **Index and inspect a query.** Add a non-unique index for a frequently filtered employee column. Use EXPLAIN before and after; discuss selectivity and the cost of maintaining the index.
42. **Create and test a stored function.** Write a deterministic salary-band function and call it in a SELECT. Test values at each boundary.
43. **Write a stored procedure.** Create a procedure that accepts a department ID and raise percentage, reports the matching employee count, and updates only that department. Test it inside a transaction and roll back.
44. **Add an audit trigger.** Create a salary audit table and an AFTER UPDATE trigger that stores old and new salaries only when salary changes. Verify the audit row and then roll back a test update.
45. **Generate payroll totals.** Use GROUP BY WITH ROLLUP to show department subtotals and a grand total. Label the rollup row with GROUPING().

## Applied SQL and JDBC practice

46. **Keep a partial order.** Insert an order and two order details in a transaction. Add savepoints so you can roll back the second detail while preserving the order and first detail; verify and commit only the intended state.
47. **Load CSV data safely.** Check `secure_file_priv`, create a staging table, and import a correctly formatted practice CSV with LOAD DATA INFILE. Validate row counts and malformed values before moving clean rows into the target table.
48. **Apply least privilege.** Create a dedicated practice user and a role with only SELECT access to a reporting view. Grant the role, inspect effective grants, then revoke access and clean up.
49. **Write a safe JDBC lookup.** In Java, use MySQL Connector/J and a PreparedStatement with a department ID parameter. Iterate the ResultSet with try-with-resources and demonstrate that input is treated as data.
50. **Build a transactional JDBC batch.** Insert several practice employees using PreparedStatement batching with auto-commit disabled. Commit if all rows succeed; otherwise roll back, close resources, and report SQL exceptions without exposing credentials.

## Completion checklist

- Confirm each query returns the intended rows, including edge cases such as duplicate values, NULLs, empty groups, and unmatched joins.
- Use transactions for test DML and verify the before-and-after state before deciding to commit.
- Review indexes with EXPLAIN rather than assuming an index improves every query.
- Keep practice credentials out of source control and use parameterized SQL for values supplied by users.
