
Topic(s): SQL
Date: 09-12-2026

| Term | Definition |
| ---- | ---------- |
| SQL | Structured Query Language used to define manipulate and query relational data. |
| MySQL | An open-source relational database management system that implements SQL. |
| Database | An organized collection of related data. |
| DBMS | Software that stores retrieves and manages databases. |
| RDBMS | A DBMS that stores data in related tables. |
| Schema | The blueprint of database objects columns types and constraints. |
| Instance | The rows stored in a database at a particular time. |
| Table | A relation made of rows and columns. |
| Row | A record or tuple representing one instance of an entity. |
| Column | An attribute or field with a name and data type. |
| Domain | The permitted set of values for a column. |
| Entity integrity | The rule that each row has a unique non-NULL primary key. |
| Referential integrity | The rule that foreign-key values match a parent key or are NULL. |
| Domain integrity | The rule that values satisfy their type and constraints. |
| INT | Exact whole-number type suitable for identifiers and counts. |
| BIGINT | Larger exact integer type for very large identifiers or counters. |
| DECIMAL | Exact fixed-point number with precision and scale ideal for money. |
| FLOAT | Approximate single-precision number for measurements where small rounding is acceptable. |
| DOUBLE | Approximate double-precision number for scientific or statistical values. |
| CHAR(n) | Fixed-length string useful for consistently sized values such as codes. |
| VARCHAR(n) | Variable-length string suitable for most names and text fields. |
| TEXT | Large variable-length text when a bounded VARCHAR is not appropriate. |
| DATE | Calendar date without a time component. |
| TIME | Time of day or duration without a date. |
| DATETIME | Date and time stored without timezone conversion. |
| TIMESTAMP | Date and time commonly used for audit values with timezone conversion behavior. |
| YEAR | Four-digit year value for year-only data. |
| BOOLEAN | MySQL alias for TINYINT(1) commonly used for true or false flags. |
| JSON | Structured JSON document data that MySQL can validate and query. |
| ENUM | A string column restricted to a predefined list of values; use carefully. |
| NULL | Missing or unknown value; it is not zero or an empty string. |
| Primary key | A unique non-NULL identifier; one primary-key constraint is chosen per table. |
| Foreign key | A column or columns referencing a key in another table. |
| Candidate key | A minimal set of columns that uniquely identifies a row. |
| Alternate key | A candidate key not selected as the primary key. |
| Super key | Any column set that uniquely identifies a row even if it is not minimal. |
| Composite key | A key made from two or more columns. |
| UNIQUE | Constraint that prevents duplicate non-NULL values while allowing NULL according to MySQL rules. |
| NOT NULL | Constraint requiring a value in a column. |
| DEFAULT | Value automatically used when an INSERT omits a column. |
| CHECK | Boolean rule enforced by modern MySQL versions. |
| ON DELETE CASCADE | Deletes child rows when the referenced parent row is deleted. |
| ON DELETE SET NULL | Sets child foreign keys to NULL when the parent is deleted. |
| ON UPDATE CASCADE | Updates child foreign keys when a referenced parent key changes. |
| AUTO_INCREMENT | MySQL mechanism that generates increasing indexed numeric values. |
| ERD | Entity relationship diagram showing entities attributes and relationships. |
| Cardinality | Maximum relationship count such as one or many. |
| Multiplicity | Minimum and maximum participation such as 0..1 or 1..*. |
| Junction table | Table implementing a many-to-many relationship with foreign keys. |
| Normalization | Organizing data to reduce redundancy and modification anomalies. |
| 1NF | Atomic values no repeating groups and unique rows. |
| 2NF | 1NF plus every non-key attribute depends on the whole composite key. |
| 3NF | 2NF plus no transitive dependency from a non-key to another non-key. |
| BCNF | Every determinant in a functional dependency is a candidate key. |
| Functional dependency | Relationship where one attribute set determines another such as EmployeeID to Name. |
| DDL | Data Definition Language for database structure: CREATE ALTER DROP TRUNCATE and RENAME. |
| CREATE | Creates a database table view index procedure function or other object. |
| ALTER | Changes an existing object such as adding or modifying a column. |
| DROP | Removes an object and its data or definition. |
| TRUNCATE | Removes all rows while retaining table structure; generally auto-commits. |
| RENAME | Changes an object name such as RENAME TABLE. |
| DML | Data Manipulation Language for changing rows: INSERT UPDATE and DELETE. |
| INSERT | Adds one or more rows to a table. |
| UPDATE | Changes columns in rows matching a condition. |
| DELETE | Removes rows matching a condition. |
| UPSERT | Insert-or-update behavior using ON DUPLICATE KEY UPDATE. |
| INSERT IGNORE | Skips certain insert errors and reports warnings instead. |
| REPLACE | Deletes a conflicting row then inserts the replacement row. |
| DQL | Data Query Language; SELECT and its filtering grouping joining and ordering clauses. |
| SELECT | Reads and projects data from one or more sources. |
| DCL | Data Control Language for permissions: GRANT REVOKE users and roles. |
| GRANT | Assigns privileges to a user or role. |
| REVOKE | Removes privileges or role assignments. |
| TCL | Transaction Control Language: START TRANSACTION COMMIT ROLLBACK and SAVEPOINT. |
| START TRANSACTION | Begins an explicit transaction. |
| COMMIT | Permanently saves transaction changes. |
| ROLLBACK | Undoes uncommitted changes in the current transaction. |
| SAVEPOINT | Marks a point to which part of a transaction can be rolled back. |
| ROLLBACK TO SAVEPOINT | Undoes changes after a savepoint while keeping the transaction open. |
| WHERE | Filters individual rows before grouping. |
| HAVING | Filters groups after GROUP BY aggregation. |
| ORDER BY | Sorts the result set ascending or descending. |
| GROUP BY | Forms groups for aggregate calculations. |
| DISTINCT | Removes duplicate result rows. |
| LIMIT | Restricts how many rows are returned. |
| OFFSET | Skips rows before LIMIT returns results. |
| Alias | Temporary name for a table or expression using AS. |
| INNER JOIN | Returns only rows with matches on both sides. |
| LEFT JOIN | Returns every left row and matching right values or NULL. |
| RIGHT JOIN | Returns every right row and matching left values or NULL. |
| FULL OUTER JOIN | Returns all matches and nonmatches; MySQL emulates it with LEFT JOIN UNION RIGHT JOIN. |
| CROSS JOIN | Returns the Cartesian product of both tables. |
| SELF JOIN | Joins a table to itself using aliases. |
| Equi join | Join whose condition uses equality. |
| Theta join | Join whose condition can use operators other than equality. |
| NATURAL JOIN | Automatically joins same-named columns; often risky because schema changes alter behavior. |
| UNION | Combines compatible result sets and removes duplicates. |
| UNION ALL | Combines compatible result sets without removing duplicates. |
| Aggregate function | Calculates one result per group such as COUNT SUM AVG MIN or MAX. |
| COUNT(*) | Counts rows including rows whose columns are NULL. |
| COUNT(column) | Counts non-NULL values in that column. |
| CASE | Conditional expression that returns a value based on conditions. |
| COALESCE | Returns the first non-NULL expression. |
| IFNULL | MySQL function replacing NULL with a specified value. |
| NULLIF | Returns NULL when two expressions are equal otherwise the first expression. |
| String function | Function such as CONCAT UPPER LENGTH SUBSTRING or REPLACE for text. |
| Date function | Function such as NOW CURDATE YEAR DATEDIFF or DATE_ADD for dates and times. |
| CAST | Converts an expression to a target type. |
| Subquery | Query nested inside another query or expression. |
| Scalar subquery | Subquery returning one value used as an expression. |
| Correlated subquery | Subquery that refers to a row from its outer query and runs conceptually per row. |
| EXISTS | Tests whether a subquery returns at least one row. |
| IN | Tests whether a value equals any value in a list or subquery. |
| ANY | Compares a value to at least one value returned by a subquery. |
| ALL | Compares a value to every value returned by a subquery. |
| CTE | Named temporary result defined with WITH for one statement. |
| Recursive CTE | CTE that references itself for hierarchies or sequences. |
| View | Stored SELECT definition that behaves like a virtual table. |
| View versus CTE | A view persists as a database object while a CTE exists only for one statement. |
| Window function | Calculates across related rows without collapsing them; uses OVER. |
| ROW_NUMBER | Assigns unique sequential numbers within a window. |
| RANK | Ranks with gaps after ties. |
| DENSE_RANK | Ranks without gaps after ties. |
| PARTITION BY | Divides window-function rows into independent groups. |
| LAG and LEAD | Access a previous or following row in a window. |
| Index | Auxiliary structure that speeds lookups at storage and write cost. |
| Composite index | Index over multiple columns whose leftmost prefix is important. |
| EXPLAIN | Shows the optimizer plan and access strategy for a query. |
| Trigger | Automatically runs before or after row events such as INSERT UPDATE or DELETE. |
| Stored procedure | Named server program invoked with CALL that can return result sets and use IN OUT or INOUT parameters. |
| Stored function | Named routine returning one value and usable in expressions. |
| Procedure versus function | A procedure is called with CALL and may change data; a function returns a value and is expression-oriented. |
| DELIMITER | Client command used to change statement terminators while defining routines or triggers. |
| ACID | Atomicity consistency isolation and durability properties of transactions. |
| Isolation level | Controls visibility and concurrency anomalies between transactions. |
| READ UNCOMMITTED | Lowest isolation; permits dirty reads. |
| READ COMMITTED | Sees committed data and can allow non-repeatable reads. |
| REPEATABLE READ | MySQL InnoDB default that gives stable transaction snapshots. |
| SERIALIZABLE | Highest isolation; transactions behave most like serial execution. |
| Dirty read | Reading another transaction’s uncommitted change. |
| Non-repeatable read | Reading the same row twice and seeing different committed values. |
| Phantom read | Repeated predicate query sees newly inserted or removed matching rows. |
| Deadlock | Transactions wait cyclically for locks; MySQL rolls one back. |
| MVCC | Multi-version concurrency control allowing consistent snapshot reads. |
| FOR UPDATE | Locking read for rows a transaction intends to update. |
| DCL privilege | Permission such as SELECT INSERT UPDATE DELETE CREATE or EXECUTE. |
| Role | Named collection of privileges that can be granted to users. |
| JDBC | Java API for connecting to and working with relational databases. |
| JDBC driver | Database-specific implementation used by JDBC to communicate with MySQL. |
| Connection | JDBC session created through DriverManager or a DataSource. |
| PreparedStatement | Parameterized JDBC statement that improves safety and reuse. |
| ResultSet | Cursor-like JDBC object containing rows returned by a query. |
| CallableStatement | JDBC object for invoking stored procedures and handling parameters. |
| try-with-resources | Java construct that automatically closes JDBC resources. |
| SQL injection | Attack caused by concatenating untrusted input into SQL; prevent with parameters. |
| MySQL Connector/J | Official JDBC driver for MySQL using a jdbc:mysql URL. |
| Transaction in JDBC | Use setAutoCommit(false) then commit or rollback and restore settings. |
| Batch update | JDBC technique using addBatch and executeBatch for efficient repeated DML. |
| secure_file_priv | MySQL setting limiting permitted LOAD DATA and OUTFILE paths. |
| Safe update mode | MySQL client protection against UPDATE or DELETE without a key-based filter. |
