
Separating persistence from business logic. This includes:

- Model definitions
- Repositories accessing database

## Why?

- Separation of concerns
- Swap storage: MongoDB, MySQL, PostgreSQL, etc.
- Easy unit testing: inject a mock or in-memory DAO instead of a real database