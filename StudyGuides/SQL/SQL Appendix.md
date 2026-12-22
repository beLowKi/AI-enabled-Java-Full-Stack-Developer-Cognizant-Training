
Important SQL and MySQL concepts, from relational foundations to database programming and application access.

| Term | Definition |
| ---- | ---------- |
| SQL | Structured Query Language used to define, read, change, and control relational data. |
| MySQL | A relational database management system that implements SQL and includes MySQL-specific syntax. |
| DBMS | Software that stores, retrieves, and manages data in databases. |
| RDBMS | A DBMS that organizes data into related tables and enforces relational rules. |
| Database | An organized collection of data and database objects. |
| Schema | The structure and organization of database objects such as tables and views. |
| Table | A named relation organized into columns and rows. |
| Row | A record containing values for one table entry. |
| Column | A named attribute with a defined data type and optional constraints. |
| Data type | A rule describing the kind of values a column can store. |
| Domain | The valid set of values for a column. |
| NULL | A marker for missing or unknown data; it is not zero or an empty string. |
| Relational model | A model that represents data as relations and links them with keys. |
| Entity | A real-world object or concept represented by stored data. |
| Attribute | A property of an entity represented by a column. |
| ERD | An entity relationship diagram showing entities and their relationships. |
| Cardinality | The number of related rows allowed in a relationship such as one-to-many. |
| Normalization | Organizing tables to reduce duplicated data and modification anomalies. |
| 1NF | First normal form requires atomic column values and no repeating groups. |
| 2NF | Second normal form requires 1NF and full dependency on every part of a composite key. |
| 3NF | Third normal form requires 2NF and no transitive dependency on a non-key attribute. |
| BCNF | Boyce-Codd normal form requires every determinant to be a candidate key. |
| Functional dependency | A rule where one attribute set uniquely determines another attribute set. |
| Primary key | The chosen unique and non-NULL identifier for each row in a table. |
| Candidate key | A minimal set of columns that can uniquely identify a row. |
| Alternate key | A candidate key not selected as the primary key. |
| Superkey | Any set of columns that uniquely identifies a row. |
| Foreign key | A column set that references a key in another table and enforces referential integrity. |
| Composite key | A key made from two or more columns. |
| UNIQUE constraint | A rule that prevents duplicate values in a column or column set. |
| NOT NULL constraint | A rule that requires a column to have a value. |
| DEFAULT constraint | A value supplied automatically when an insert omits a column. |
| CHECK constraint | A Boolean condition that valid inserted or updated values must satisfy. |
| Referential integrity | The rule that a foreign key references a valid parent key or is NULL when allowed. |
| Entity integrity | The rule that each row has a unique non-NULL primary key. |
| AUTO_INCREMENT | A MySQL column attribute that generates increasing numeric identifiers. |
| ON DELETE CASCADE | A foreign-key action that deletes dependent child rows when a parent is deleted. |
| ON DELETE SET NULL | A foreign-key action that clears child references when a parent is deleted. |
| ON UPDATE CASCADE | A foreign-key action that propagates a changed parent key to child rows. |
| Junction table | A table with foreign keys that implements a many-to-many relationship. |
| INT | An exact integer type commonly used for identifiers and counts. |
| BIGINT | An exact integer type with a larger range than INT. |
| DECIMAL | An exact fixed-point numeric type suited to money and precise quantities. |
| FLOAT | An approximate numeric type suited to values where small rounding errors are acceptable. |
| CHAR(n) | A fixed-length character type suited to consistently sized strings. |
| VARCHAR(n) | A variable-length character type with a declared maximum length. |
| TEXT | A variable-length character type intended for larger text values. |
| DATE | A calendar date without a time of day. |
| TIME | A time of day or duration without a calendar date. |
| DATETIME | A date and time value stored without automatic timezone conversion. |
| TIMESTAMP | A date and time type whose stored and displayed values use session timezone conversion. |
| JSON | A MySQL type for validated JSON documents that can be queried with JSON functions. |
| DDL | Data Definition Language for creating and changing database structures. |
| DML | Data Manipulation Language for inserting, updating, and deleting rows. |
| DQL | Data Query Language for reading rows, commonly with SELECT. |
| DCL | Data Control Language for managing users, roles, and privileges. |
| TCL | Transaction Control Language for managing transactions and savepoints. |
| CREATE | A DDL command that creates a database object. |
| ALTER | A DDL command that changes the structure of an existing object. |
| DROP | A DDL command that removes an object and its definition. |
| TRUNCATE | A DDL command that removes all table rows while retaining the table definition. |
| INSERT | A DML command that adds rows to a table. |
| UPDATE | A DML command that changes rows matching a condition. |
| DELETE | A DML command that removes rows matching a condition. |
| SELECT | A query command that projects and returns data from one or more sources. |
| WHERE | A clause that filters individual rows before grouping and aggregation. |
| ORDER BY | A clause that sorts returned rows in ascending or descending order. |
| GROUP BY | A clause that groups rows for aggregate calculations. |
| HAVING | A clause that filters groups after aggregation. |
| DISTINCT | A SELECT modifier that removes duplicate result rows. |
| LIMIT | A MySQL clause that caps the number of returned rows. |
| OFFSET | A MySQL clause that skips rows before returning a limited result. |
| Alias | A temporary name assigned to a table or output expression. |
| LIKE | A pattern-matching operator using `%` for any sequence and `_` for one character. |
| BETWEEN | An inclusive range operator for values between two endpoints. |
| IN | An operator that tests whether a value matches any value in a list or subquery. |
| IS NULL | A predicate that tests whether an expression has the NULL marker. |
| INNER JOIN | A join that returns rows with matching values on both sides. |
| LEFT JOIN | A join that preserves every left row and fills unmatched right columns with NULL. |
| RIGHT JOIN | A join that preserves every right row and fills unmatched left columns with NULL. |
| FULL OUTER JOIN | A join that preserves matches and nonmatches from both sides; MySQL requires an emulation. |
| CROSS JOIN | A join that returns every possible combination of rows from both inputs. |
| SELF JOIN | A join that relates rows in a table to other rows in the same table. |
| UNION | A set operator that combines compatible query results and removes duplicates. |
| UNION ALL | A set operator that combines compatible query results while retaining duplicates. |
| Aggregate function | A function such as COUNT, SUM, AVG, MIN, or MAX that summarizes rows. |
| COUNT(*) | An aggregate that counts rows regardless of NULL column values. |
| COUNT(column) | An aggregate that counts only rows where the named column is not NULL. |
| CASE | A conditional expression that returns a value based on matching conditions. |
| COALESCE | A function that returns the first non-NULL expression in its argument list. |
| Subquery | A query nested inside another query or expression. |
| Scalar subquery | A subquery that returns one value for use as an expression. |
| Correlated subquery | A subquery that refers to a value from its outer query. |
| EXISTS | A predicate that tests whether a subquery returns at least one row. |
| Derived table | A subquery in the FROM clause that acts as a table for one statement. |
| CTE | A named query expression declared with WITH for use in one statement. |
| Recursive CTE | A CTE that refers to itself to traverse hierarchies or generate sequences. |
| Window function | A function that calculates across related rows without collapsing them into one row per group. |
| OVER | A clause that defines the rows and ordering used by a window function. |
| PARTITION BY | A window clause that divides rows into independent calculation groups. |
| ROW_NUMBER | A window function assigning a distinct sequential number to each row in a partition. |
| RANK | A window function assigning equal ranks to ties and leaving gaps after ties. |
| DENSE_RANK | A window function assigning equal ranks to ties without gaps. |
| LAG | A window function that reads a value from a preceding row. |
| LEAD | A window function that reads a value from a following row. |
| Index | An auxiliary data structure that can speed up reads at the cost of storage and write work. |
| Composite index | An index over multiple columns whose leading column order affects its usefulness. |
| EXPLAIN | A statement that displays the query optimizer's planned access strategy. |
| View | A named stored SELECT definition that can be queried like a virtual table. |
| Stored procedure | A named server routine invoked with CALL that can accept parameters and execute statements. |
| Stored function | A named routine that returns a value and can be used in expressions. |
| Trigger | A server routine that runs automatically before or after a table row event. |
| DELIMITER | A MySQL client command that changes the statement terminator while defining routines. |
| UPSERT | An insert operation that updates an existing row when a key conflict occurs. |
| ACID | Atomicity, consistency, isolation, and durability properties of reliable transactions. |
| Transaction | A group of operations treated as one unit that can be committed or rolled back. |
| COMMIT | A transaction command that makes the current transaction's changes permanent. |
| ROLLBACK | A transaction command that undoes uncommitted changes. |
| SAVEPOINT | A named marker inside a transaction used as a partial rollback target. |
| Isolation level | A transaction setting that controls visibility and concurrency behavior. |
| Dirty read | Reading a value another transaction changed but has not committed. |
| Non-repeatable read | Getting different committed values when reading the same row twice in a transaction. |
| Phantom read | Seeing a different set of rows when repeating a predicate query in a transaction. |
| Deadlock | A cycle of transactions waiting for locks held by one another. |
| MVCC | Multi-version concurrency control that allows consistent reads using row versions. |
| FOR UPDATE | A locking read used to reserve selected rows for a transaction's update. |
| Privilege | A permission such as SELECT, INSERT, UPDATE, DELETE, or EXECUTE. |
| Role | A named collection of database privileges that can be granted to users. |
| Least privilege | The practice of granting only the permissions required for a task. |
| SQL injection | A vulnerability caused by treating untrusted input as executable SQL syntax. |
| JDBC | The Java API for connecting to relational databases and executing SQL. |
| JDBC driver | A database-specific implementation that lets a Java application communicate through JDBC. |
| PreparedStatement | A parameterized JDBC statement that separates SQL structure from input values. |
| ResultSet | A JDBC object for iterating over rows returned by a query. |
| CallableStatement | A JDBC object used to invoke stored procedures. |
| try-with-resources | A Java construct that automatically closes JDBC resources implementing AutoCloseable. |
| secure_file_priv | A MySQL setting that restricts permitted server-side import and export file paths. |
