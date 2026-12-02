
Joins in RDBMS combine rows from 2 tables in query returns. For example, if you want to get all "customer" rows plus their respective "accounts" rows (linked through a FK), you'd use a JOIN. It would result in 1 row for every Customer=>Account combination. They come in a few different forms.

| Type       | Description                                                                                                                                     |
| ---------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| INNER JOIN | Only matching rows (join key is defined and matched in both row)                                                                                |
| LEFT JOIN  | All of left table's row are included but only matched rows from right table                                                                     |
| RIGHT JOIN | Inverse of LEFT JOIN                                                                                                                            |
| OUTER JOIN | All rows from both tables are included regardless of if there's a match                                                                         |
| CROSS JOIN | Every row combination is included                                                                                                               |
| SELF       | A column is a FK to another column within the table; e.g., Employees with a "manager_id" column that points to another Employee's "employee_id" |
| EQUI       | Joins with = operator                                                                                                                           |
| THETA      | EQUI with any other operator                                                                                                                    |
| NATURAL    | Matches same-named columns from 2 tables                                                                                                        |
