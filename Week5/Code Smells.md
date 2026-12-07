
To get some experience with code smells and identifying them with AI, I used the following prompt to analyze my BankOperations.java for Project 1.

## Prompt

You are a senior Java developer. Identify the code smells in BankOperations.java and report their location, description, and severity \[1-5\] formatted as a markdown table. 

## Response

Severity: **1 = minor**, **5 = most serious**.

| Location                                                                      | Code smell                                         | Description                                                                                                                                                                                          | Severity |
| ----------------------------------------------------------------------------- | -------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------: |
| `BankOperations.java:32–968`                                                  | **God class / multiple responsibilities**          | One class handles schema initialization, customer and account persistence, banking operations, transaction history, and row mapping. This makes changes harder to isolate and test.                  |        5 |
| `BankOperations.java:397–645`                                                 | **Duplicated database workflows**                  | Deposit, withdrawal, and transfer repeat JDBC setup, transaction management, and transaction recording logic. Shared helpers could reduce duplication and keep behavior consistent.                  |        4 |
| `BankOperations.java:181–185`, `217–230`, and similar catch blocks throughout | **Overly broad exception handling**                | Catching `Exception` and wrapping it with a message obscures the original error context; attaching it as suppressed rather than as the cause also makes exception chains less direct.                |        4 |
| `BankOperations.java:34, 46–49`                                               | **Unsafe lazy singleton**                          | The unsynchronized `getInstance()` can create multiple instances during concurrent calls, potentially running initialization more than once.                                                         |        3 |
| `BankOperations.java:37–39, 55–187`                                           | **Initialization coupled to service construction** | Creating the service instance opens a database connection and performs schema changes. This makes object creation dependent on database availability and mixes startup/schema work into the service. |        4 |
| `BankOperations.java:398–400, 427–440, 470–520, 919, 933`                     | **Floating-point money representation**            | Monetary amounts are represented and read as `double`, despite being stored as `DECIMAL`. Binary floating-point can introduce rounding errors in financial calculations.                             |        5 |
| `BankOperations.java:857–885`                                                 | **Unnecessary database work for UUID generation**  | A generated UUID is checked with a database query before use, adding a connection and query for each generated reference. This adds coupling and work for a value designed to be practically unique. |        2 |

## Review

Classifying BankOperations as a "God class" is accurate because, for this project, we were instructed to merge what would usually be put into dedicated "Repository" classes into one class. Thus, this one class handles database communication for Customer, Account, Transaction, and TransactionSummary entities, which goes against SRP (single-responsibility principle).

Additionally, the model stated that this Singleton implementation is unsafe because its "getInstance" method isn't synchronized. Thus, 2 threads could call it at once and potentially assign "instance" twice. I agree that this would be a problem in a multi-threaded application, but this is not. Granted, I did not tell the model the scope of the project/class, so its assessment makes sense.
