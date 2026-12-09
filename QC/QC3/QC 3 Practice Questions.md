
These are AI-generated practice questions based on the Week 3–4 curriculum, not the actual QC questions.

## Testing, Maven, and Logging

1. What are the JUnit Platform, Jupiter, and Vintage, and how do they relate?
2. Compare a unit test with an integration test. When would you use Mockito?
3. Describe the Red-Green-Refactor cycle and Arrange-Act-Assert.
4. What do `@BeforeEach`, `@AfterEach`, `@BeforeAll`, and `@AfterAll` do?
5. When would you use a parameterized test, `assertThrows`, or `assertAll`?
6. Compare a Mockito mock with a stub. What do `when(...).thenReturn(...)` and `verify(...)` do?
7. What do `@Mock`, `@InjectMocks`, and `@ExtendWith(MockitoExtension.class)` do?
8. What is the difference between line coverage and branch coverage? Why is coverage not the same as test quality?
9. What is Maven's POM, and how does Maven resolve a transitive dependency?
10. Compare Maven's `compile`, `test`, `package`, `install`, and `deploy` phases.
11. What is the difference between a logging facade such as SLF4J and an implementation such as Logback?
12. When should an application log at DEBUG, INFO, WARN, or ERROR? Why is log rotation useful?

## Java I/O, Collections, and Functional Programming

13. Compare byte streams with character streams. Which would you choose for an image and for a UTF-8 text file?
14. How do buffering and `try-with-resources` improve file I/O?
15. What are `Path` and `Files` used for in Java NIO?
16. Compare `List`, `Set`, `Queue`, and `Map`. Why is `Map` not a subtype of `Collection`?
17. Compare `ArrayList` and `LinkedList` for indexed reads, iteration, and insertion in the middle.
18. Compare `HashSet`, `LinkedHashSet`, and `TreeSet`.
19. Compare `HashMap`, `LinkedHashMap`, `TreeMap`, and `ConcurrentHashMap`.
20. How do `equals()` and `hashCode()` affect `HashMap` and `HashSet` lookups?
21. What is a hash collision? What does a fail-fast iterator signal?
22. Compare `Comparable` and `Comparator`. How would you sort employees by department and then salary?
23. What problem do generics solve? What is the benefit of `List<String>` over a raw `List`?
24. What is a functional interface? Name the abstract methods of `Function`, `Predicate`, `Consumer`, and `Supplier`.
25. How do a lambda and a method reference relate to a functional interface?
26. What is the difference between `map` and `flatMap` in a stream?
27. Which stream operations are intermediate, and which are terminal? When does a lazy pipeline execute?
28. How can `Collectors.groupingBy` and `counting` summarize a collection?
29. When is `Optional` useful? Why should callers generally avoid an unchecked `get()`?

## Concurrency and Modern Java

30. Compare a process with a thread, and concurrency with parallelism.
31. Compare `Thread`, `Runnable`, and `Callable`. Why is `ExecutorService` usually preferred for managing tasks?
32. What does `Future.get()` do? What is the difference between `start()` and directly calling `run()`?
33. Name the six `Thread.State` values. How do `sleep()`, `wait()`, and `join()` differ?
34. What is a race condition? Why is `count++` not an atomic operation?
35. Compare `synchronized`, `volatile`, `AtomicInteger`, and `ReentrantLock`.
36. What are deadlock, livelock, and starvation? Give one prevention strategy for each.
37. Describe the producer-consumer problem. Why is `BlockingQueue` often safer than hand-written `wait()` / `notify()` logic?
38. What are virtual threads, and what type of workload are they intended to help?
39. What is a record, and what boilerplate does Java generate for it?
40. What does a sealed class restrict? Explain `final`, `sealed`, and `non-sealed` permitted subclasses.
41. How does pattern matching for `instanceof` avoid a separate cast?

## JDBC and Data Mapping

42. Describe the usual JDBC flow from obtaining a connection through reading a `ResultSet`.
43. Compare `Statement`, `PreparedStatement`, and `CallableStatement`.
44. How does a `PreparedStatement` help prevent SQL injection? Which query parts cannot be bound as ordinary values?
45. Compare `executeQuery()`, `executeUpdate()`, and `execute()`.
46. How do JDBC auto-commit, `commit()`, and `rollback()` work together?
47. Why should JDBC `Connection`, `PreparedStatement`, and `ResultSet` use try-with-resources?
48. What is JDBC batch processing, and when can it improve performance?
49. What is a connection pool, and why should an application avoid opening a fresh connection for every operation?
50. What are an Entity, DTO, and mapper? How does MapStruct generate mapping code?

## NoSQL and MongoDB

51. What is NoSQL, and what are its four common database families?
52. Compare a MongoDB database, collection, document, and field with relational database terminology.
53. What is BSON, and what does MongoDB's `_id` field do?
54. When should related data be embedded? When should it be referenced?
55. How do flexible schemas and MongoDB JSON Schema validation work together?
56. Compare `find()` with `findOne()`, and `updateOne()` with `replaceOne()`.
57. Explain the difference between a MongoDB filter, projection, and update document.
58. How do `$set`, `$inc`, `$push`, `$addToSet`, and `$pull` differ?
59. What is an upsert? What could go wrong if an update filter is too broad?
60. What is a compound index, and why does its field order matter?
61. How can `explain("executionStats")` help diagnose a slow MongoDB query?
62. What do `$match`, `$group`, and `$sort` do in an aggregation pipeline?
63. What problem do replica sets solve? What problem does sharding solve?
64. During a network partition, what trade-off does CAP describe?

## MongoDB Query Practice

Use the following sample documents in a `books` collection. The queries below use `mongosh` syntax:

```javascript
db.books.insertMany([
  {
    title: "The Silent City",
    author: "A. Rao",
    year: 2018,
    genres: ["mystery", "fiction"],
    available: true,
    copies: 4,
    publisher: { name: "North Press", country: "IN" }
  },
  {
    title: "Java in Practice",
    author: "M. Chen",
    year: 2022,
    genres: ["technology", "education"],
    available: true,
    copies: 7,
    publisher: { name: "Code House", country: "US" }
  },
  {
    title: "The Old Harbor",
    author: "S. Patel",
    year: 1942,
    genres: ["fiction", "history"],
    available: false,
    copies: 0,
    publisher: { name: "North Press", country: "IN" }
  },
  {
    title: "Mystery at Noon",
    author: "A. Rao",
    year: 2021,
    genres: ["mystery", "fiction", "thriller"],
    available: true,
    copies: 2,
    publisher: { name: "North Press", country: "IN" }
  }
])
```

### Exercises and sample answers

1. Find books published after 2010 and return only title and year (hide `_id`).

   ```javascript
   db.books.find(
     { year: { $gt: 2010 } },
     { _id: 0, title: 1, year: 1 }
   )
   ```

2. Find books in the mystery genre with at least two copies, sorted newest first.

   ```javascript
   db.books.find(
     { genres: "mystery", copies: { $gte: 2 } }
   ).sort({ year: -1 })
   ```

3. Find books published from 2015 through 2022, inclusive, in either mystery or technology.

   ```javascript
   db.books.find({
     year: { $gte: 2015, $lte: 2022 },
     genres: { $in: ["mystery", "technology"] }
   })
   ```

4. Find books containing both `mystery` and `fiction`, and show the publisher's country.

   ```javascript
   db.books.find(
     { genres: { $all: ["mystery", "fiction"] } },
     { _id: 0, title: 1, "publisher.country": 1 }
   )
   ```

5. Add one copy to every available book by A. Rao.

   ```javascript
   db.books.updateMany(
     { author: "A. Rao", available: true },
     { $inc: { copies: 1 } }
   )
   ```

6. Add the `award-winner` genre to The Silent City without adding a duplicate if it is already present.

   ```javascript
   db.books.updateOne(
     { title: "The Silent City" },
     { $addToSet: { genres: "award-winner" } }
   )
   ```

7. Upsert a book called Mongo Basics with year 2025 and an initial `available` value of true.

   ```javascript
   db.books.updateOne(
     { title: "Mongo Basics" },
     {
       $set: { author: "L. Kim", year: 2025, available: true },
       $setOnInsert: { genres: ["technology"], copies: 1 }
     },
     { upsert: true }
   )
   ```

8. Create an index useful for filtering by genre and sorting by year, then inspect the query plan.

   ```javascript
   db.books.createIndex({ genres: 1, year: -1 })

   db.books.find({ genres: "mystery" })
     .sort({ year: -1 })
     .explain("executionStats")
   ```

9. Calculate the average publication year and number of books for each author.

   ```javascript
   db.books.aggregate([
     {
       $group: {
         _id: "$author",
         averageYear: { $avg: "$year" },
         bookCount: { $sum: 1 }
       }
     },
     { $sort: { averageYear: -1 } }
   ])
   ```

10. Find books published since 2015 and summarize the number of books and total copies by publisher country.

    ```javascript
    db.books.aggregate([
      { $match: { year: { $gte: 2015 } } },
      {
        $group: {
          _id: "$publisher.country",
          bookCount: { $sum: 1 },
          totalCopies: { $sum: "$copies" }
        }
      },
      { $sort: { totalCopies: -1 } }
    ])
    ```

11. Remove only the sample book published in 1942.

    ```javascript
    db.books.deleteOne({ title: "The Old Harbor", year: 1942 })
    ```

12. Explain why this query is not equivalent to replacing a full book document:

    ```javascript
    db.books.updateOne(
      { title: "The Silent City" },
      { $set: { available: false } }
    )
    ```

    It changes only `available`; the other fields remain. `replaceOne()` replaces the matched document's contents (apart from its immutable `_id`) with the replacement document.
