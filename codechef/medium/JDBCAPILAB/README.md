# JDBCAPILAB

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Student Record Manager using JDBC

You are building a small student record system using  **JDBC**  and an in-memory SQLite database.

Your program must connect to the database, store student records, retrieve individual records, and display all stored records.

Each student has:

- id
- name
- marks

The database table is:

```
CREATE TABLE students (
    id INTEGER PRIMARY KEY,
    name TEXT,
    marks INTEGER
);

```

 **Supported Operations** 

The program must process the following commands:

- ADD id name marks - Insert a new student.
- GET id - Display the student with the given ID.
- LIST - Display all students sorted by ID.

For `GET`, if the student does not exist, print:

```
NOT_FOUND

```

For `LIST`, if no students exist, print:

```
EMPTY

```

 **Task** 

Complete the given Java program using JDBC API components.

Your implementation must:

- Use DriverManager to establish the database connection.
- Use a Connection object to communicate with the database.
- Use Statement to create the students table.
- Use PreparedStatement for ADD and GET operations.
- Use ResultSet to read records returned by SQL queries.
- Handle database errors using SQLException.
- Use the following in-memory SQLite database:

```
jdbc:sqlite::memory:

```

The project will already contain the required SQLite JDBC dependency.

You can modify the `input.txt` file in your workspace if you want to change or test different inputs for your program.

 **Input Format** 

- The first line contains an integer Q, the number of operations.
- Each of the next Q lines contains one operation.

 **Output Format** 

For every `GET` and `LIST` operation, print the required result.

Each student must be printed in the format:

```
id name marks

```

For `LIST`, print each student on a separate line.

 **Sample Input** 

```
7
ADD 101 Alice 85
ADD 102 Bob 91
GET 101
GET 105
LIST
ADD 103 Charlie 78
GET 103

```

 **Sample Output** 

```
101 Alice 85
NOT_FOUND
101 Alice 85
102 Bob 91
103 Charlie 78

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-28T16:22:08.025Z  

```cpp
Connection represents the database connection, PreparedStatement is used to execute parameterized SQL queries, and ResultSet stores the rows returned by a query.

```

---

[View on CodeChef](https://www.codechef.com/problems/JDBCAPILAB)