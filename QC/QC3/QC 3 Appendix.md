
Topic(s): Advanced Java, NoSQL / MongoDB, JDBC, Testing, and Agile
Date: 12-08-2026

| Term | Definition |
| ---- | ---------- |
| SDLC | Software Development Life Cycle: the process of planning, analyzing, designing, building, testing, deploying, and maintaining software. |
| Waterfall | A sequential SDLC model in which phases are largely completed one after another. |
| Agile | An iterative approach that delivers working software in small increments and adapts to feedback and change. |
| Scrum | An Agile framework that organizes work into time-boxed Sprints with defined accountabilities, events, and artifacts. |
| Product Owner | Scrum accountability responsible for maximizing product value and ordering the Product Backlog. |
| Scrum Master | Scrum accountability that helps the team understand Scrum and improve its effectiveness. |
| Sprint | A fixed-length event, one month or less, in which the team works toward a Sprint Goal and creates a usable increment. |
| User story | A short requirement from a user's perspective, commonly written “As a…, I want…, so that…”. |
| Story point | A relative estimate of effort, complexity, uncertainty, and risk; it is not a direct time estimate. |
| JUnit | A Java testing framework for writing and running automated tests. |
| JUnit Platform | The test-launching and discovery foundation used by JUnit and compatible test engines. |
| JUnit Jupiter | JUnit 5's programming model and engine for writing tests, assertions, and extensions. |
| Unit test | A fast test of a small unit of behavior in isolation, typically with dependencies replaced by test doubles. |
| Integration test | A test that checks multiple components working together, often with a real database or application context. |
| TDD | Test-Driven Development: repeat the Red (failing test), Green (minimal passing code), and Refactor cycle. |
| Arrange-Act-Assert | A test structure: prepare inputs and dependencies, invoke the behavior, then check outcomes. |
| `@Test` | JUnit annotation marking a method as a test. |
| `@BeforeEach` / `@AfterEach` | JUnit lifecycle annotations for setup and cleanup around each test method. |
| `@BeforeAll` / `@AfterAll` | JUnit lifecycle annotations for setup and cleanup once per test class. |
| Parameterized test | A test run repeatedly with different arguments, commonly using `@ParameterizedTest` and a source annotation. |
| Assertion | A check that makes a test pass or fail based on expected behavior, such as `assertEquals` or `assertThrows`. |
| Mockito | A Java mocking library used to isolate a class from its collaborators in tests. |
| Mock | A test double that records interactions so a test can verify behavior. |
| Stub | A test double configured to return predetermined data or throw an exception. |
| `@Mock` | Mockito annotation that creates a mock dependency. |
| `@InjectMocks` | Mockito annotation that creates the object under test and injects its mock dependencies. |
| Stubbing | Defining a mock's response, for example `when(repo.findById(id)).thenReturn(value)`. |
| Verification | Checking that a mock was called as expected, for example `verify(repo).save(entity)`. |
| Code coverage | A measure of which source lines or branches were executed by tests; it does not by itself prove test quality. |
| Maven | A Java build and dependency-management tool whose project configuration is commonly stored in `pom.xml`. |
| POM | Project Object Model: Maven's XML project configuration, including coordinates, dependencies, and build plugins. |
| Maven dependency | A library declared in a POM for Maven to resolve and add to a project's classpath. |
| Transitive dependency | A dependency brought in by another declared dependency. |
| Maven repository | A location for Maven artifacts; local, central, and configured remote repositories are common types. |
| Maven lifecycle | An ordered set of build phases; reaching a later phase runs earlier phases in that lifecycle. |
| Maven phase | A named step such as `compile`, `test`, `package`, `install`, or `deploy` in a build lifecycle. |
| Logging | Recording diagnostic and operational events with context and severity so software can be monitored and troubleshot. |
| Log level | A severity threshold controlling which events are recorded; common levels are TRACE, DEBUG, INFO, WARN, and ERROR. |
| SLF4J | A logging facade that lets application code use a common API with a chosen logging implementation. |
| Logback / Log4j | Java logging implementations that format, filter, route, and persist log events. |
| Log rotation | Creating new log files and archiving or deleting old ones based on size or time to limit disk use. |
| Java I/O | APIs for reading and writing data from files, memory, or other input/output endpoints. |
| Byte stream | An `InputStream` or `OutputStream` family API that reads or writes raw bytes, suitable for binary data. |
| Character stream | A `Reader` or `Writer` family API that reads or writes text as characters with character encoding. |
| Buffered I/O | I/O that uses an in-memory buffer to reduce expensive underlying read or write operations. |
| `Path` and `Files` | NIO APIs for representing filesystem paths and performing file operations such as reading, writing, and copying. |
| `try-with-resources` | Java syntax that automatically closes resources implementing `AutoCloseable`, including streams and JDBC objects. |
| Serialization | Converting an object or data structure to a storable or transferable representation; choose a safe, explicit format for external data. |
| Java Collections Framework | Interfaces and implementations for groups of objects, including `List`, `Set`, `Queue`, and `Map`. |
| `Collection` vs `Collections` | `Collection` is a root interface for groups of elements; `Collections` is a utility class of static algorithms and wrappers. |
| `List` | An ordered collection that permits duplicates and supports index-based access. |
| `Set` | A collection that does not contain duplicate elements according to its equality rules. |
| `Queue` / `Deque` | Interfaces for processing elements in queue order; a deque supports insertion and removal at both ends. |
| `Map` | A key-to-value data structure; it is part of the Collections Framework but does not extend `Collection`. |
| `ArrayList` | Resizable-array list with fast indexed access and typically costly insertion or removal near the beginning. |
| `LinkedList` | Doubly linked list implementation of `List` and `Deque`; index traversal is linear and per-element overhead is higher. |
| `HashSet` | Hash-table-backed set offering expected constant-time basic operations when hashes are well distributed. |
| `TreeSet` | Sorted set backed by a balanced tree, typically with logarithmic add, remove, and lookup. |
| `HashMap` | Hash-table-backed map that allows one null key and null values; it does not guarantee iteration order. |
| `LinkedHashMap` | Hash map that maintains predictable insertion order, or access order when configured. |
| `TreeMap` | Sorted map backed by a balanced tree, ordered by natural key order or a comparator. |
| `ConcurrentHashMap` | Thread-safe map designed for concurrent access; it does not permit null keys or values. |
| Hash collision | Situation in which distinct keys produce the same hash bucket; equality checks distinguish the keys. |
| `equals()` / `hashCode()` contract | Equal objects must have equal hash codes; hash-based collections rely on both methods being implemented consistently. |
| Fail-fast iterator | An iterator that may throw `ConcurrentModificationException` when a collection is structurally changed outside that iterator during traversal. |
| `Comparable` | Interface defining a type's natural ordering through `compareTo`. |
| `Comparator` | Strategy object or lambda that defines an external ordering through `compare`. |
| Generics | Compile-time type parameters that enable reusable, type-safe classes and methods while reducing casts. |
| Lambda expression | An inline implementation of a functional interface's single abstract method. |
| Functional interface | An interface with exactly one abstract method; it can be implemented with a lambda or method reference. |
| Method reference | Compact lambda syntax that refers to an existing method, such as `String::trim`. |
| `Function<T,R>` | Functional interface that accepts a `T` and returns an `R`. |
| `Predicate<T>` | Functional interface that tests a `T` and returns a boolean. |
| `Consumer<T>` / `Supplier<T>` | Functional interfaces that respectively accept a value without returning one, or provide a value without input. |
| Stream | A single-use, lazy pipeline for processing elements from a source; it does not store the data itself. |
| Intermediate / terminal operation | Intermediate stream operation returns another stream and is lazy; a terminal operation produces a result or side effect and triggers processing. |
| `map` / `flatMap` | Stream operations that transform each value, or transform and flatten nested streams, respectively. |
| Collector | A reduction strategy used with streams to build results such as lists, grouped maps, or joined strings. |
| `Optional<T>` | A container representing a value that may be absent, commonly used as a return type for optional results. |
| Concurrency / parallelism | Concurrency is managing overlapping tasks; parallelism is executing tasks at the same instant on multiple processing units. |
| Thread | A path of execution within a process; Java threads share heap objects but have their own call stacks. |
| `Runnable` / `Callable<V>` | Task interfaces; `Runnable` has no result, while `Callable` returns a value and may throw checked exceptions. |
| `ExecutorService` | API for submitting tasks to managed worker threads and controlling their lifecycle. |
| `Future<V>` | Handle for a result that may become available later; `get()` waits for completion. |
| Thread pool | Reusable worker threads that execute submitted tasks, limiting the cost and number of concurrently running threads. |
| Virtual thread | Lightweight Java thread intended to make large numbers of blocking tasks practical; available as a permanent feature in Java 21. |
| Thread lifecycle state | One of `NEW`, `RUNNABLE`, `BLOCKED`, `WAITING`, `TIMED_WAITING`, or `TERMINATED`. |
| Race condition | Incorrect behavior caused by timing-dependent interleaving of threads accessing shared mutable state. |
| Critical section | Code that accesses shared state and must be protected from unsafe concurrent execution. |
| `synchronized` | Java monitor-based mutual exclusion that also establishes visibility guarantees for synchronized access. |
| `volatile` | Ensures visibility and ordering for a variable between threads, but does not make compound operations such as `count++` atomic. |
| Atomic class | A `java.util.concurrent.atomic` class that supports thread-safe atomic operations, often using compare-and-set. |
| Lock / `ReentrantLock` | Explicit mutual-exclusion API offering features such as timed acquisition; acquired locks must be released, usually in `finally`. |
| Deadlock | A liveness failure where threads wait indefinitely for locks held by one another. |
| Livelock | Threads remain active and react to each other but repeatedly fail to make useful progress. |
| Starvation | A thread is repeatedly denied needed CPU time or a resource while other threads continue. |
| `BlockingQueue` | Thread-safe queue whose `put` and `take` operations wait when capacity is full or the queue is empty. |
| Producer–consumer pattern | Concurrent design where producers create work and consumers process it, commonly coordinated with a `BlockingQueue`. |
| JDBC | Java Database Connectivity: the Java API for connecting to relational databases and executing SQL. |
| JDBC driver | Database-specific implementation that lets JDBC applications communicate with a database. |
| `Connection` | JDBC interface representing a database session, used for statements and transaction control. |
| `Statement` / `PreparedStatement` | JDBC interfaces for executing SQL; `PreparedStatement` binds parameter values separately from SQL text. |
| `ResultSet` | JDBC cursor-like interface for reading rows returned by a query. |
| JDBC transaction | A group of database changes committed together or rolled back; typically disable auto-commit and explicitly commit or roll back. |
| SQL injection | Vulnerability where untrusted input is interpreted as SQL code; use parameterized statements and least-privilege accounts. |
| Batch processing | Executing multiple similar database operations together to reduce round trips. |
| Connection pool | Reusable pool of database connections that avoids repeatedly establishing expensive connections. |
| DTO | Data Transfer Object: a type that carries data across application boundaries without exposing internal persistence entities. |
| MapStruct | Annotation-based Java mapper that generates type-safe mapping code at compile time. |
| NoSQL | Broad category of non-relational data stores, including document, key-value, wide-column, and graph databases. |
| CAP theorem | In a distributed system, when a network partition occurs, a design must trade off consistency and availability for that partition. |
| MongoDB | Document-oriented NoSQL database that stores BSON documents in collections. |
| Database / collection / document / field | MongoDB hierarchy: a database contains collections, collections contain documents, and documents contain fields. |
| BSON | Binary JSON encoding used by MongoDB; it supports types such as ObjectId, Date, and Decimal128. |
| `_id` | Required unique identifier field in each MongoDB document; MongoDB generates an ObjectId by default if omitted. |
| ObjectId | Common 12-byte MongoDB identifier, represented as 24 hexadecimal characters and containing a timestamp component. |
| Flexible schema | MongoDB documents in a collection can have different fields; schema validation can enforce selected requirements and types. |
| Embedding | Storing related data as nested fields or arrays in one document, useful when data is read together and remains bounded. |
| Referencing | Storing another document's identifier instead of embedding it, useful for shared, independently accessed, or unbounded related data. |
| MongoDB CRUD | Create, Read, Update, and Delete operations performed with methods such as `insertOne`, `find`, `updateOne`, and `deleteOne`. |
| Projection | Selection of which document fields a MongoDB query returns. |
| MongoDB query operator | An operator such as `$gt`, `$in`, `$or`, `$exists`, or `$elemMatch` used in a filter or update. |
| Update operator | An operator such as `$set`, `$inc`, `$push`, or `$addToSet` that modifies document fields without replacing the whole document. |
| Upsert | Update behavior that inserts a new document when no document matches the filter, when enabled with `{ upsert: true }`. |
| MongoDB index | Data structure that can speed up filters and sorts at the cost of storage and write work. |
| Compound index | Index over multiple fields; field order matters and determines which query prefixes it can support. |
| `explain("executionStats")` | MongoDB query-plan inspection that reports execution details, including index scans and documents examined. |
| Aggregation pipeline | Ordered stages that transform and summarize documents, such as `$match`, `$group`, `$project`, and `$sort`. |
| Replica set | Group of MongoDB servers maintaining the same data and providing redundancy and automatic failover. |
| Sharding | Distributing a collection's data across servers to scale storage and workload horizontally. |
| Record | Java data-oriented class that provides component-based accessors and generated methods such as `equals`, `hashCode`, and `toString`. |
| Sealed class / interface | Type that restricts which classes may directly extend or implement it using `permits`. |
| `final` / `sealed` / `non-sealed` | Required choices for a direct permitted subtype: stop further extension, restrict it further, or reopen extension. |
| Pattern matching for `instanceof` | Type test that declares a correctly typed pattern variable when the test succeeds, reducing explicit casts. |
