# DAOLAB01

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Student Record Management Using DAO Pattern

A college application stores student records in a SQLite database. Each student has:

- id - unique student ID
- name - student name
- grade - student grade level

The project files, database, interfaces, and basic class structure are already provided.

Your task is to complete the missing code using the  **DAO (Data Access Object) pattern**.

The application must support the following operations:

- Add a new student.
- Find a student by ID.
- Retrieve all students.
- Update a student's name and grade.
- Delete a student by ID.

All database-access logic must remain inside `StudentDAOImpl`.

Use JDBC, `PreparedStatement`, `ResultSet`, and try-with-resources where required.

Do not write SQL or JDBC code inside `Main.java`.

 **Database** 
A SQLite database named `students.db` is already provided.
It contains an initially empty `students` table equivalent to:

```
CREATE TABLE students (
    id INTEGER PRIMARY KEY,
    name TEXT NOT NULL,
    grade INTEGER NOT NULL
);

```

You do not need to create or modify the database structure.

 **TASK** 
Complete the missing portions of the provided code.
You must:

- Initialize the fields of the Student object in its constructor.
- Complete the getter and setter methods in Student.java.
- Implement addStudent() using INSERT.
- Implement getStudentById() using SELECT.
- Implement getAllStudents() and convert each database row into a Student object.
- Implement updateStudent() using UPDATE.
- Implement deleteStudent() using DELETE.
- Use PreparedStatement for all CRUD operations.
- Use try-with-resources for JDBC resources.
- Keep all persistence logic inside StudentDAOImpl.

 **Expected Output** 

```
102 Liam 11
102 Liam 12
103 Sophia 12

```

This output corresponds to the operations already provided in `Main.java`:

- Student 102 is retrieved before update.
- Student 102 is then updated to grade 12.
- Student 101 is deleted.
- The remaining students are displayed in ID order.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:06:18.947Z  

```cpp
The persistence logic includes creating the database connection, preparing the SQL query, binding the id parameter, executing the query, processing the ResultSet, and converting the retrieved row into an Employee object.

This database-access logic should be moved to the EmployeeDAOImpl class.

The EmployeeDAO interface should declare:

Employee getEmployeeById(int id);

```

---

[View on CodeChef](https://www.codechef.com/problems/DAOLAB01)