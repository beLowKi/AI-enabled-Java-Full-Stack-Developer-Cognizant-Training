
These are database objects used to optimize searches on particular column(s). For example, an index is always created for the PRIMARY KEY of a table so if you wanted to search the Employees table by, say, its "employee_id" PK, it could be done faster.

SQL indexes use B-Tree structure (a lot of pointers to shave how many values must be compared). This trades storage and insert efficiency for read efficiency--especially useful for databases that are read way more than written to.