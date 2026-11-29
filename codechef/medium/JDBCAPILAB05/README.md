# JDBCAPILAB05

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Bank Transfer using JDBC

You are implementing a student registration system using  **JDBC batch updates**.

The application stores student records in an SQLite database. Each student contains:

- id
- name
- marks

The `students` table must contain:

```
CREATE TABLE students (
    id INTEGER PRIMARY KEY,
    name TEXT,
    marks INTEGER
);

```

Instead of inserting students one at a time, all student records must be inserted using JDBC batch processing.

 **Task** 

Complete the given Java program by implementing the following methods:

- createTable(Connection con) Create the students table using a Statement.
- insertBatch(Connection con, List<Student> students) Create a parameterized PreparedStatement. Bind the student's id, name, and marks. Call addBatch() for every student. Execute all inserts using a single executeBatch() call. Return the int[] produced by executeBatch().
- getStudents(Connection con) Retrieve all students from the database sorted by id. Read the records using ResultSet. Return them as a List<Student>.

 **Mandatory Implementation Requirements** 

Your solution must:

- Use Statement to create the table.
- Use PreparedStatement for inserting students.
- Use parameter binding with setInt() and setString().
- Use addBatch() for every student.
- Use executeBatch() to execute the inserts.
- Store and return the update counts returned by executeBatch().
- Use ResultSet to retrieve student records.
- Use try-with-resources to manage JDBC resources.
- Do Not call executeUpdate() separately for each student.
### Expected Output

```
Batch results: [1, 1, 1]
Registered Students:
1 Alice 85
2 Bob 90
3 Charlie 78

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:00:23.864Z  

```cpp
A batch update groups multiple SQL operations for execution together. addBatch() adds operations to the batch, while executeBatch() executes them and returns an array containing the result of each operation.
```

---

[View on CodeChef](https://www.codechef.com/problems/JDBCAPILAB05)