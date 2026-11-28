# MITADVJAVA02

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Student Management Application
### Aim

Develop a Java web application that allows users to register students and view all registered student records.

### Problem Statement

You are building a  **Student Management Application**  using:

- JSP for displaying student records
- Servlets for handling HTTP requests
- JDBC for database operations
- SQLite for storing student data

Each student contains:

- id
- name
- email

The SQLite database uses the following table:

```
CREATE TABLE IF NOT EXISTS students (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    email TEXT NOT NULL UNIQUE
);

```

The database connection and table creation logic are already implemented.

Your task is to complete the missing code in `StudentServlet.java` and `students.jsp`.

### Task 1: Complete StudentServlet.java

Complete the `doPost()` and `doGet()` methods.

#### In doPost()

Write the required code to:

- Read the student's name from the request.
- Read the student's email from the request.
- Set the name and email values in the provided PreparedStatement.
- Execute the INSERT statement to save the student.
- Redirect the user to /student after the student is successfully added.

Do not modify the existing database connection or SQL query.

#### In doGet()

Write the required code to:

- Read every student record from the provided ResultSet.
- For each record, create a String[] containing: student ID student name student email
- Add each String[] to the existing students list.
- Store the completed list in the request attribute named "students".
- Forward the request to students.jsp.

Do not modify the provided `SELECT` query.

### Task 2: Complete students.jsp

Complete the missing portions of `students.jsp`.

Write the required JSP/HTML code to:

- Add the following table headings: ID Name Email
- Inside the existing loop, display: student ID student name student email
- Display each student in a separate table row.

Use the `students` request attribute already provided by `StudentServlet`.

### Expected Application Flow

When a student is submitted:

```
Name: Tejas
Email: tejas@example.com

```

the servlet should store the student in the SQLite database.

Opening the student list should display:

```
Registered Students

ID    Name     Email
1     Tejas    tejas@example.com

```

If multiple students are registered, all students should be displayed in ascending order of their generated ID.

### Important

Only complete the missing `TODO` sections in:

```
StudentServlet.java
students.jsp

```

Keep the existing class names, servlet mapping, SQL queries, database URL, request attribute name, and project structure unchanged.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-28T16:27:10.108Z  

```cpp
    <a
        class="button"
        href="${pageContext.request.contextPath}/"
    >
        Add Another Student
    </a>

</div>

</body>

</html>
```

---

[View on CodeChef](https://www.codechef.com/problems/MITADVJAVA02)