
These are organized collection or related data. They help with logical and spacial organization and can make storing and reading large amounts of data more efficient.

## DBMS

Software that stores, retrieves, and manages databases

## RDBMS

A DBMS that keeps data in related tables. This involves things like PK (primary key) and FK (foreign key) which only have meaning more any individual row in a table because of its relationship to other rows or tables.

### Important Concepts

| Term               | Defintion                                                                                                                                                                                                                           |
| ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| PK (primary key)   | Unique identifier within a table. e.g., an "employees" table may have a PK called "employee_id". It's always an index, UNIQUE, and NOT NULL.                                                                                        |
| FK (foreign key)   | A column that points to another table's column--usually its PK. e.g., "employees" table may have a FK called "department_id" which points to the "id" column of the "departments" table. This creates a relationship between 2 rows |
| Degree/Cardinality | Refers to the relationship between 2 tables; i.e., one-to-many, many-to-many, etc.                                                                                                                                                  |
| Schema             | Refers to a database                                                                                                                                                                                                                |
