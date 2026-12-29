# Java Learning Examples

This repository contains Java, Git, and SQL examples and lesson notes. The files are organized into [`offline_classes/`](./offline_classes/) and [`online_classes/`](./online_classes/).

## Offline Classes (`offline_classes/`)

| File | Topics |
|---|---|
| [`java-runtime-architecture.java`](./offline_classes/java-runtime-architecture.java) | JDK, JRE, JVM, and runtime basics |
| [`primitives-arrays-and-operators.java`](./offline_classes/primitives-arrays-and-operators.java) | Primitive types, constants, arrays, operators, and casting |
| [`control-flow-and-loops.java`](./offline_classes/control-flow-and-loops.java) | Conditional statements, loops, `break`, and `continue` |
| [`oop-classes-and-encapsulation.java`](./offline_classes/oop-classes-and-encapsulation.java) | Classes, objects, constructors, `this`, `super`, and encapsulation |
| [`oop-inheritance-and-polymorphism.java`](./offline_classes/oop-inheritance-and-polymorphism.java) | Abstract classes, interfaces, inheritance, and polymorphism |
| [`exception-handling-patterns.java`](./offline_classes/exception-handling-patterns.java) | Exception handling, custom exceptions, `throw`, and `throws` |
| [`collections-framework-demo.java`](./offline_classes/collections-framework-demo.java) | Lists, sets, maps, queues, iterators, and comparators |
| [`generics-and-try-with-resources.java`](./offline_classes/generics-and-try-with-resources.java) | Generics, bounded types, wildcards, and try-with-resources |
| [`memory-management-and-gc.java`](./offline_classes/memory-management-and-gc.java) | Stack and heap concepts, garbage collection, and `StringBuilder` |
| [`inventory-management-mini-project.java`](./offline_classes/inventory-management-mini-project.java) | Inventory example using classes, exceptions, and collections |
| [`functional-interfaces-and-lambdas.java`](./offline_classes/functional-interfaces-and-lambdas.java) | Lambda expressions, functional interfaces, and method references |
| [`stream-operations-and-collectors.java`](./offline_classes/stream-operations-and-collectors.java) | Stream operations, collectors, and parallel streams |
| [`optional-and-datetime-api.java`](./offline_classes/optional-and-datetime-api.java) | `Optional` and the `java.time` API |
| [`concurrency-and-completablefuture.java`](./offline_classes/concurrency-and-completablefuture.java) | `Callable`, `Future`, `CompletableFuture`, and concurrency |
| [`java-records-sealed-pattern-matching.java`](./offline_classes/java-records-sealed-pattern-matching.java) | Modern syntax including `var`, records, sealed classes, and pattern matching |

## Day-by-day examples and notes

| Files | Topics |
|---|---|
| [`functional-interface-attendance.java`](./offline_classes/functional-interface-attendance.java) and [`functional-interface-notes.txt`](./offline_classes/functional-interface-notes.txt) | Functional interfaces and anonymous functions, with an employee-attendance example |
| [`lambda-shopping-billing.java`](./offline_classes/lambda-shopping-billing.java) and [`lambda-expressions-notes.txt`](./offline_classes/lambda-expressions-notes.txt) | Lambda expressions and common lambda forms |
| [`streams-order-analytics.java`](./offline_classes/streams-order-analytics.java) and [`streams-api-notes.txt`](./offline_classes/streams-api-notes.txt) | Stream intermediate and terminal operations |

## Online Classes (`online_classes/`)

### Modern Java (9–21) — [`modern-java/`](./online_classes/modern-java/)

| File | Topics |
|---|---|
| [`immutable-list-set-examples.java`](./online_classes/modern-java/immutable-list-set-examples.java) | `List.of()`, `Set.of()`, `List.copyOf()` |
| [`immutable-map-examples.java`](./online_classes/modern-java/immutable-map-examples.java) | `Map.of()`, `Map.ofEntries()`, `Map.copyOf()` |
| [`string-api-enhancements.java`](./online_classes/modern-java/string-api-enhancements.java) | `isBlank()`, `strip()`, `repeat()`, `lines()`, `indent()`, `formatted()` |

### Git & Version Control — [`git/`](./online_classes/git/)

| File | Topics |
|---|---|
| [`git-workflow-and-branching.md`](./online_classes/git/git-workflow-and-branching.md) | `init`, `clone`, `add`, `commit`, `push`, `pull`, `.gitignore`, SSH setup, branches, `merge`, `rebase`, conflicts |

### Databases & SQL — [`sql/`](./online_classes/sql/)

| File | Topics |
|---|---|
| [`rdbms-keys-and-constraints.sql`](./online_classes/sql/rdbms-keys-and-constraints.sql) | RDBMS usage, keys, and constraints |
| [`rdbms-relationships.sql`](./online_classes/sql/rdbms-relationships.sql) | 1:1, 1:N, and M:N table relationships |
| [`database-normalization-forms.sql`](./online_classes/sql/database-normalization-forms.sql) | Normalization from 1NF to 3NF |
| [`sql-ddl-and-insert.sql`](./online_classes/sql/sql-ddl-and-insert.sql) | `CREATE TABLE` and `INSERT INTO` |
| [`sql-update-delete-queries.sql`](./online_classes/sql/sql-update-delete-queries.sql) | `UPDATE` and `DELETE` with `WHERE` |
| [`sql-select-filtering-sorting.sql`](./online_classes/sql/sql-select-filtering-sorting.sql) | `SELECT`, `WHERE`, `AND`, `OR`, `NOT`, `ORDER BY` |
| [`sql-operators-in-between-like.sql`](./online_classes/sql/sql-operators-in-between-like.sql) | `IN`, `NOT IN`, `BETWEEN`, and `LIKE` |
| [`sql-food-delivery-case-study.sql`](./online_classes/sql/sql-food-delivery-case-study.sql) | Food delivery database practice problem |

### Spring Boot E-Commerce Backend — [`ecommerce-backend/`](./online_classes/ecommerce-backend/)

| Path | Topics |
|---|---|
| [`ecommerce-backend/`](./online_classes/ecommerce-backend/) | FakeStore API integration, Product CRUD, `@Valid` input validation, `GlobalExceptionHandler`, Spring Data JPA pagination, and [`postman_collection.json`](./online_classes/ecommerce-backend/postman_collection.json) |