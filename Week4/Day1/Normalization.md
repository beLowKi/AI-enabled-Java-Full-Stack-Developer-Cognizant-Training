
Refers to a set of design standards meant to make databases more efficient and understandable--the main focus being reducing redundant (duplicate) data.

| Form | Rule                                                    | Violation in our table                                  | Fix                                                 |
| ---- | ------------------------------------------------------- | ------------------------------------------------------- | --------------------------------------------------- |
| 1NF  | Atomic values, no repeating groups, every row unique    | Projects = "Portal, Mobile App"                         | One row per employee-project pair                   |
| 2NF  | 1NF + no column depends on only part of a composite key | Key (EmpID, ProjectID), but Name depends on EmpID alone | Move employee columns to Employee                   |
| 3NF  | 2NF + no transitive dependency (non-key -> non-key)     | EmpId => Dept => DeptLocation                           | Move location to  Department                        |
| BCNF | Every determinant is a candidate key                    | (Student, Course) => Trainer, but Trainer => Course     | Split into (Trainer, Course) and (Student, Trainer) |
