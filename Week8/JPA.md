
Stands for Java Persistence API. It's an ORM mechanism for Java applications. Boilerplate for JDBC is extracted such that devs can manage Java objects instead of SQL statements. However, it's just a specifications. It requires an implementation, and [[Hibernate]] is the most widely used one.

## Features

- **Entity management**: maps Java classes to database tables
- **Query language**: JPQL (Java persistence Query Language), which is an OOP language that translate to SQL

## Architecture

- Persistence
	- Bootstraps JPA from persistence.xml
- EntitityManagerFactory
	- Built once per persistence unit
- EntityManager
- EntityTransaction
- Query / Criteria API
- JPA Provider