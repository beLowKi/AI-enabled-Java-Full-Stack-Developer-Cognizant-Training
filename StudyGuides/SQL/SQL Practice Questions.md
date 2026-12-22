
Fifty SQL and MySQL interview practice questions. Questions progress from core concepts to query design, performance, concurrency, security, and JDBC.

1. What is SQL, and how is it different from MySQL?
2. Compare a DBMS with an RDBMS. What does a relational table represent?
3. Explain rows, columns, data types, and NULL. How does NULL differ from zero and an empty string?
4. How would you choose between INT, DECIMAL, FLOAT, VARCHAR, DATE, DATETIME, and TIMESTAMP?
5. What are primary keys, candidate keys, alternate keys, and composite keys?
6. How do foreign keys enforce referential integrity? Compare CASCADE, SET NULL, and RESTRICT behavior.
7. When would you use NOT NULL, UNIQUE, DEFAULT, and CHECK constraints?
8. Explain one-to-one, one-to-many, and many-to-many relationships. What is a junction table?
9. What problems do normalization and the 1NF, 2NF, and 3NF forms address?
10. Classify CREATE, INSERT, SELECT, GRANT, and COMMIT into DDL, DML, DQL, DCL, or TCL.
11. Compare DELETE, TRUNCATE, and DROP in what they remove and whether the table remains.
12. What can go wrong with UPDATE or DELETE when the WHERE clause is missing or incorrect?
13. Why are explicit column lists recommended for INSERT statements?
14. What does AUTO_INCREMENT do? How can an application retrieve its generated value?
15. What is an UPSERT in MySQL? Compare `ON DUPLICATE KEY UPDATE` with `REPLACE`.
16. Explain SQL's logical query processing order and why SELECT aliases may not be usable in WHERE.
17. Compare WHERE and HAVING. When should each filter be applied?
18. What is the difference between filtering with `= NULL` and `IS NULL`?
19. Compare INNER JOIN and LEFT JOIN. How can a condition in WHERE accidentally remove unmatched LEFT JOIN rows?
20. What is a self join, and how can it represent an employee-manager relationship?
21. What result does a CROSS JOIN produce? When might that be useful?
22. MySQL has no direct FULL OUTER JOIN syntax. How can you return matched and unmatched rows from both tables?
23. Compare JOIN and UNION. What must be compatible for a UNION?
24. Compare UNION and UNION ALL in behavior and performance.
25. How do COUNT(*), COUNT(column), and COUNT(DISTINCT column) differ?
26. What is the difference between GROUP BY and ORDER BY?
27. What is a scalar subquery? How does a correlated subquery differ from a non-correlated one?
28. Compare IN and EXISTS. Why can NOT IN return unexpected results when NULLs occur?
29. Explain the meaning of `> ANY` and `> ALL` when a subquery returns multiple values.
30. What is a CTE? Compare a CTE, a derived table, and a view.
31. How does a recursive CTE work? Name a problem it can solve.
32. How do ROW_NUMBER, RANK, and DENSE_RANK differ when values tie?
33. What is a window frame? How would you calculate a running total or moving average?
34. How would you find the second-highest distinct salary while accounting for ties?
35. How can a query find duplicate values or identify records missing a related row?
36. When should you use CASE, COALESCE, IFNULL, and NULLIF?
37. Name useful MySQL string, date/time, numeric, and type-conversion functions.
38. What is an index, and what are its tradeoffs for reads, writes, and storage?
39. How does a composite index's column order affect which queries can use it?
40. What information does EXPLAIN provide? What would you inspect when a query is slow?
41. What is a view? How can `WITH CHECK OPTION` constrain updates through a view?
42. Compare a stored procedure, a stored function, and a trigger.
43. What are IN, OUT, and INOUT routine parameters? Why might a MySQL client need DELIMITER?
44. Explain ACID and describe a transaction using START TRANSACTION, COMMIT, ROLLBACK, and SAVEPOINT.
45. Compare READ UNCOMMITTED, READ COMMITTED, REPEATABLE READ, and SERIALIZABLE.
46. Define dirty reads, non-repeatable reads, and phantom reads. What is MVCC?
47. What causes a deadlock? How should a transaction-aware application respond?
48. How do GRANT, REVOKE, and roles support least-privilege database access?
49. How do parameterized JDBC statements prevent SQL injection? What are the roles of Connection, PreparedStatement, and ResultSet?
50. How should a JDBC application manage resources, transactions, batch updates, and SQL exceptions?
