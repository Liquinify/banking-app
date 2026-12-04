1. Users and authentication

Register and log in with a password. Hash it with MessageDigest (SHA-256 with a salt)
Roles: CUSTOMER, ADMIN.
Covers: classes, constructors, encapsulation, enums, String/StringBuilder, static vs instance, final, access modifiers, equals/hashCode/toString.

2. Account types

Abstract Account with SavingsAccount, CheckingAccount (overdraft limit).
Interfaces: InterestBearing, Withdrawable.
Covers: inheritance, abstract classes, interfaces (including default methods), polymorphism, method overriding/overloading, instanceof with pattern matching.

3. Core transactions

Deposit, withdraw, transfer between accounts, and balance inquiry.
Use BigDecimal for all money, with rounding modes.
Reject invalid input (negative amounts, insufficient funds, closed accounts) via custom exceptions: InsufficientFundsException (checked) and InvalidAmountException (unchecked).
Covers: operators, control flow (if, switch expressions, loops), exceptions (checked vs unchecked, try/catch/finally), BigDecimal.

4. Transaction history

Every operation creates an immutable Transaction record (id, type, amount, timestamp, balance after).
Filter history by date range and type, sort by date or amount, and show the last N.
Covers: records, java.time (LocalDateTime, Duration), collections (List, Map, Set, Deque), Comparable/Comparator, arrays (for example a fixed-size recent-activity buffer, plus a 2D array for a monthly report grid).

5. Statements and analytics

Monthly statement with total deposits/withdrawals, average balance, and spending grouped by category.
Top 5 largest transactions, and a customer ranking by total balance (admin only).
Covers: lambdas, method references, the Stream API (filter, map, reduce, groupingBy, summingInt), Optional, text blocks for formatting, String.format/printf.

6. Interest and fees engine

Monthly interest calculation, with a compound interest formula implemented recursively as well as iteratively.
A pluggable FeePolicy (flat, percentage, tiered) chosen at runtime.
Covers: recursion, functional interfaces, the strategy pattern, Function/Predicate/Supplier, sealed interfaces for fee types.

7. Persistence

Save and load all data to JSON or CSV files with java.nio.file (Files, Path), using try-with-resources.
Optionally add Java serialization as a comparison, and an append-only audit log.
Covers: I/O and NIO, try-with-resources, IOException handling, Scanner, parsing and formatting.

8. Generic utilities

Write your own Repository<T, ID> interface with InMemoryRepository<T, ID> and FileRepository<T, ID> implementations.
Write a small generic Result<T> or Pair<A, B> type, and a bounded generic method such as findMax(List<T extends Comparable<T>>).
Add a simple custom linked list or stack for an “undo last transaction” feature.
Covers: generics (bounded types, wildcards), inner/nested classes, Iterable/Iterator, hashCode contracts, packages and layering.

9. Concurrency

Simulate multiple customers transacting at once using an ExecutorService.
Make balance updates thread-safe (synchronized or ReentrantLock), and show what goes wrong without it (a race condition test).
Add a scheduled job (ScheduledExecutorService) that applies monthly interest, and use ConcurrentHashMap and AtomicLong for ID generation.
Covers: threads, Runnable/Callable, Future/CompletableFuture, synchronization, atomics, concurrent collections, deadlock avoidance when transferring between two accounts.

10. Admin and misc

Admin menu: view all accounts, freeze/unfreeze, and generate a bank-wide report.
Settings via a .properties file, and logging with java.util.logging (or SLF4J).
Covers: Properties, logging, var, varargs, Object methods, main argument handling, Runtime hooks (a shutdown hook to save data).

Build order
- Model and account types (features 1-2)
- Transactions, exceptions, history (3-4)
- Persistence (7)
- Streams and analytics (5)
- Fees and interest, then the generic repository (6, 8)
- Concurrency (9)
- Admin, config, and logging (10)# banking-app

## Project structure

The application follows the standard Maven source layout under `src/main/java` and
groups classes by responsibility:

- `com.example.banking` — application entry point
- `com.example.banking.auth` — registration and login
- `com.example.banking.model` — user data and roles
- `com.example.banking.repository` — user storage
- `com.example.banking.service` — banking transactions
- `com.example.banking.session` — active user session
- `com.example.banking.ui` — console menus
