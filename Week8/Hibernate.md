
It's a popular Java-based ORM (Object-relational mapping) that supports interfacing with a database through Java objects. As an additional layer of abstraction over JDBC, it handles the boilerplate involved with converting the following:

- Java objects -> database tables
- Database tables -> Java objects

## HQL

The Hibernate Query Language allows you to generate SQL statements using Java objects.

- Query not firing on table; instead fires on classes
	- This makes it easier to switch databases without accounting for their syntax differences

## Architecture

- Configuration
	- Reads hibernate.cfg.xml and the mappings
- SessionFactory
	- Built once; thread-safe factory for Sessions
- Session
	- Saves, loads, and deletes objects; not thread-safe
- Transaction
	- One unit of work; commit or rollback
- Query / Criteria
	- Fetches data with HQL, native SQL, or Criteria
- ConnectionProvider / Transaction
	- Supply JDBC connections and create Transactions

