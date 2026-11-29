# JSWINGJDBC01 - Rating 1350

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Student Registration Using Java Swing and JDBC

A college requires a desktop application to register students and store their information in a database.

Your task is to complete a Java Swing-based student registration system that allows users to enter student details, submit the registration form, and save the information using JDBC.

The application must validate student details before registration and prevent duplicate email registrations.

### Task

Complete the following two files.

1. `StudentRepository.java` : Database Operations

Implement these methods using JDBC:

- save(Student student) : Insert a student record into the registrations table using PreparedStatement.
- findByEmail(String email) : Retrieve a student by email. Return null if no record exists.
- count() : Return the total number of registered students.

2. `RegistrationForm.java` : Swing GUI

Implement these methods:

- buildForm() : Create the registration form layout using Swing components. Display name, email, course selection, a Register button, and a status message.
- registerStudent() : Read user input, validate it, and save the student using StudentRepository.

 **Note : validate the email by calling the already provided method: `EmailValidator.isValid(email)`** 

Validation requirements:

- Name, email, and course must not be empty.
- Email must follow a basic valid email format.
- Duplicate email registrations must be rejected.
- Display a success message after successful registration and an appropriate error message otherwise.

The `Student.java` and `Main.java` files are provided and must not be modified.

### Expected Application Interface

```
+----------------------------------------+
|        Student Registration            |
+----------------------------------------+
| Full Name:  [____________________]      |
| Email:      [____________________]      |
| Course:     [Select Course       v]    |
|                                        |
|              [ Register ]              |
|                                        |
| Status: Registration successful        |
+----------------------------------------+

```

### Sample Interaction 1

Input entered in the registration form:

```
Full Name: Rahul Sharma
Email: rahul@example.com
Course: Computer Science

```

User clicks Register.

Displayed message:

```
Registration successful

```

A new record is stored in the database.

### Sample Interaction 2

Input entered in the registration form:

```
Full Name: Priya Singh
Email: invalid-email
Course: Information Technology

```

Displayed message:

```
Invalid email

```

No record is inserted into the database.

### Sample Interaction 3

The user submits an email that already exists in the database.

Displayed message:

```
Email already registered

```

The existing student record remains unchanged.

 **Validation and Registration Requirements** 

- Trim leading and trailing whitespace from the name and email before validation.
- Reject empty or whitespace-only names and emails.
- Reject registration if the course is unselected or set to Select Course.
- Validate the email using the provided EmailValidator.isValid(email) method.
- Reject duplicate email registrations without modifying existing records. Duplicate detection may use findByEmail() or the database's UNIQUE constraint.
- Perform input validation in RegistrationForm.registerStudent() before saving. StudentRepository.save() is responsible for database insertion.
- Display the following exact status messages: All fields are required — Missing or unselected required fields. Invalid email — Invalid email format. Email already registered — Duplicate email. Registration successful — Successful insertion. Registration failed — Other database errors.
- Do not insert a record when validation fails.
- Any Swing layout is acceptable if all required fields, the Register button, and the status message are displayed correctly.
- Clearing the form after successful registration is optional.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T13:53:46.463Z  

```cpp
                    return new Student(
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getString("course")
                    );
                }
            }
        }

        return null;
    }

    public int count() throws SQLException {
        String sql = "SELECT COUNT(*) FROM registrations";

        try (Connection con = DriverManager.getConnection(url);
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            rs.next();
            return rs.getInt(1);
        }
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/JSWINGJDBC01)