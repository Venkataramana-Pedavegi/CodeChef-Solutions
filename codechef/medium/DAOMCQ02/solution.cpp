CourseService handles:

Business logic: validating course credits.
Persistence logic: database connection, SQL execution, and JDBC resource handling.

Mixing both creates tight coupling, making database changes harder to maintain and business logic harder to test independently.