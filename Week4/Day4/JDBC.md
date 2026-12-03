
Java database connection is how Java apps communicate with SQL databases.

Architecture:
App => JDBC API => DriverManager => JDBC driver => Database

The standard process for connecting to a MySQL database, for example, is adding the driver dependency to pom.xml (Maven), registering it using DriverManager (this is done automatically on later versions?), and calling DriverManager.getConnection to create a Connection by at least passing a URL, username, and password.

## Four Types of JDBC Driver

| Type             | Advantages                                                   | Disadvantages                                     | When to Use                                         |
| ---------------- | ------------------------------------------------------------ | ------------------------------------------------- | --------------------------------------------------- |
| JDBC-ODBC        | Works with any DB that has an ODBC driver                    | Slow double translation; removed in Java 8        | Never for new code; legacy Java 7 apps only         |
| Native API       | Faster then type 1; uses vendor-native features              | Native client on every machine; platform-specific | Legacy apps needing a native-only feature           |
| Network protocol | One client driver for many DBs; central pooling and security | Extra network hop; a middleware server to run     | Many DBs reached through one company gateway        |
| Thin / pure Java | Fastest path; pure Java, just a JAR on the classpath         | One driver per database vendor                    | Default today: MySQL, PostreSQL, Oracle, SQL Server |

## Statement vs PreparedStatement

Statement is a Java class for created and executing fixed SQL text. It cannot accept "?" placeholder variables like PreparedStatement. It's ideal for simple queries.

PreparedStatement is a pre-compiled SQL query that accepts parameters with a "?" placeholder. It's safer from SQL injection and catches incorrect syntax before it's sent to the database.

| Method        | Return Type                              | Use Case(s)                        |
| ------------- | ---------------------------------------- | ---------------------------------- |
| executeQuery  | ResultSet                                | SELECT                             |
| executeUpdate | int of number of rows affected           | INSERT, UPDATE, DELETE             |
| execute       | boolean -- true if a ResultSet came back | Any SQL; e.g., a CallableStatement |
