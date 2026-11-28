# JBEANSLAB02

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Student Lookup Using MVC Type 2

A college web application allows a user to enter a student ID and view the corresponding student details.

Implement the application using  **MVC Type 2 architecture**.

The responsibilities must be separated as follows:

- Model: StudentBean stores student data and StudentService performs student lookup.
- Controller: StudentController receives the request, calls the Model, and decides which data should be sent to the View.
- View: result.jsp displays the result.
- index.jsp provides the input form.

The application contains the following student records:

ID	Name	Course
101	Emma	Computer Science
102	Liam	Data Science
103	Sophia	Cyber Security

When a valid student ID is submitted, display the student's details.

If the student does not exist, display:

```
Student not found

```

The JSP pages must not contain student lookup or business logic.

 **What You Have to Do** 

 **1. `StudentBean.java`** 

Complete the JavaBean by:

- Initializing id, name, and course in the parameterized constructor.
- Returning the correct value from each getter.
- Updating the corresponding property in each setter.

Keep the existing no-argument constructor unchanged.

 **2. `StudentService.java`** 

Complete:

```
findStudentById(int id)

```

The method must:

- Return a StudentBean containing the corresponding student data for IDs 101, 102, and 103.
- Return null when the supplied ID does not match any student.

Student lookup logic must remain inside this class.

 **3. `StudentController.java`** 

Complete the `doGet()` method by:

- Reading the studentId request parameter.
- Converting the parameter to an integer.
- Calling findStudentById() using StudentService.
- If a student is found, storing the returned bean as:

```
request.setAttribute("student", student);

```

- If no student is found, storing:

```
request.setAttribute("message", "Student not found");

```

- Forwarding the request to:

```
result.jsp

```

Request handling must remain inside the Servlet.

 **4. `result.jsp`** 

Complete the View using  **JSP Expression Language (EL)**.

Display the following properties of the `student` request attribute:

```
id
name
course

```

Also display the `message` request attribute when no student is found.

Do not use Java scriptlets to access the `StudentBean`.

 **Check the output** 

```
curl http://localhost:8080/student-mvc-lab/student?studentId=101

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-28T15:38:08.416Z  

```cpp
MVC Type 2 should be used.

The Controller Servlet should receive and process the request.
The Model should handle data and business logic, such as service or DAO operations.
The JSP View should display the result.

This separates request handling, application logic, and presentation, making the application easier to maintain.
```

---

[View on CodeChef](https://www.codechef.com/problems/JBEANSLAB02)