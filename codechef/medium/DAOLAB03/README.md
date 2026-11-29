# DAOLAB03

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Lab - Safe JDBC Resource and Exception Handling

Hello Developers! Welcome to the  **Student DAO & Exception Handling Project** ! 🎓💾

In this project, you will build a simple  **Data Access Layer (DAO)**  using  **JDBC**  and  **SQLite**. The application allows you to  **add**,  **find**, and  **delete**  students from a database while handling database errors using a custom `DataAccessException`.

Your task is to complete the database operations in `StudentDAOImpl.java` using JDBC, prepared statements, try-with-resources, and proper exception handling.

 **Project Structure** 
You are given 5 Java files and a pre-built SQLite database:

 **1. Model** 

- Student.java → (Pre-populated) Represents a student with an id and name.

 **2. DAO Interface** 

- StudentDAO.java → (Pre-populated) Defines the database operations: addStudent(Student student) findStudent(int id) deleteStudent(int id)

 **3. DAO Implementation** 

- StudentDAOImpl.java → This is the file you will complete.
- It contains the JDBC logic for connecting to the database and performing student operations. The required sections are marked with TODO comments. A getConnection() helper and the database URL constant are already provided — call getConnection() from inside your TODO sections rather than opening connections yourself.

 **4. Custom Exception** 

- DataAccessException.java → (Pre-populated) A custom runtime exception used to wrap database-related SQLException errors while preserving the original exception as the cause.

 **5. Main** 

- Main.java → (Pre-populated) Demonstrates how to use the StudentDAO to add, find, and delete a student.

 **6. Database** 

- students.db → Pre-built SQLite database containing the students table, already created and empty. You do not need to create or modify the table.

 **Important Rules** 

- Do not change class names or method signatures.
- Do not modify Student.java.
- Do not modify StudentDAO.java.
- Do not modify DataAccessException.java.
- Do not modify Main.java.
- Do not modify the database schema.
- Do not modify the existing getConnection() method or the URL constant in StudentDAOImpl.java.
- Complete only the sections marked with TODO inside StudentDAOImpl.java.
- Use PreparedStatement for database operations.
- Use try-with-resources for JDBC resources.
- Catch SQLException and throw DataAccessException.
- Preserve the original SQLException as the cause of DataAccessException.
#### Task

 **Complete `StudentDAOImpl.java`** 
You need to implement the following three DAO operations.
 **1. `addStudent(Student student)` - Add a Student** 

- Insert the student's ID and name into the students table. Create a database connection using the existing getConnection() method. Create a PreparedStatement using the provided SQL query. Bind the student's ID and name to the query's ? parameters using PreparedStatement.setInt() and PreparedStatement.setString(). Execute the INSERT operation. If a database error occurs, catch the SQLException and throw a DataAccessException. The original SQLException must be preserved as the cause.
- For example, attempting to insert a student with an ID that already exists should result in a DataAccessException.

 **2. `findStudent(int id)` - Find a Student** 

- Retrieve a student using their ID. Create a database connection and PreparedStatement. Set the student ID as the query parameter. Execute the query using a ResultSet. If a matching record exists, create and return a Student object containing its ID and name. If no matching record exists, return null. Use try-with-resources for the ResultSet. Catch SQLException and throw a DataAccessException. Preserve the original SQLException as the cause.

 **3. `deleteStudent(int id)` - Delete a Student** 

- Delete a student using their ID. Create a database connection and PreparedStatement. Set the student ID as the query parameter. Execute the DELETE operation. Return true if a student was successfully deleted. Return false if no matching student exists. Catch SQLException and throw a DataAccessException. Preserve the original SQLException as the cause.
#### Database
- The project already includes a pre-built students.db SQLite database with the required students table, created empty - no student records are seeded ahead of time.
- You should not create the database or table yourself.
- The application connects using jdbc:sqlite:students.db

 **Expected Behaviour** 

Operation	Expected Behaviour
Add student	Inserts the student into the database
Find existing student	Returns the corresponding `Student` object
Find missing student	Returns `null`
Delete existing student	Deletes the student and returns `true`
Delete missing student	Returns `false`
Database error	Throws `DataAccessException`
Database error cause	Original `SQLException` is preserved
#### How to Run This Project
- Complete the TODO sections in StudentDAOImpl.java.
- Make sure the provided students.db file remains in the project directory.
- Run Main.java to manually verify the basic DAO operations. With a correct implementation, it should print: 101 | Aarav Deleted: true Found after delete: false
- Before submitting, make sure all required JDBC operations and exception handling are implemented correctly.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:11:56.565Z  

```cpp
The Connection, PreparedStatement, and ResultSet are not closed, which can cause resource leaks.

They should be placed inside a try-with-resources block so that JDBC resources are automatically closed after execution.

The DAO may also catch SQLException and translate it into a persistence-specific exception instead of exposing JDBC exceptions directly to upper layers.
```

---

[View on CodeChef](https://www.codechef.com/problems/DAOLAB03)