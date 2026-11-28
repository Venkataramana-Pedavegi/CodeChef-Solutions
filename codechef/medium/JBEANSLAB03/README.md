# JBEANSLAB03

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Student Management Using Action Class

Build a Java web application that manages student records using  **MVC Type 2 with Action classes**.

The application must support two operations:

- Add Student
- Search Student

The Controller must not perform these operations directly. Instead, it must select and delegate the request to the appropriate Action class.

The application starts with these students:

ID	Name	Course
101	Emma	Computer Science
102	Liam	Data Science

The architecture should follow:

```
Browser
   ↓
StudentController
   ↓
Action Class
   ↓
StudentService
   ↓
StudentBean
   ↓
Action Class
   ↓
StudentController
   ↓
JSP View

```

For an unknown student, display:

```
Student not found

```

If an existing ID is added again, display:

```
Student ID already exists

```

 **What You Have to Do** 

 **1. `StudentBean.java`** 

Complete the JavaBean used to represent student data.

Implement the missing:

- Parameterized constructor
- Getters
- Setters

The bean must correctly store:

```
id
name
course

```

 **2. `StudentService.java`** 

Complete the Model-layer operations.

#### findStudentById(int id)
- Search the existing student collection using the supplied ID.
- Return the matching StudentBean.
- Return null when no matching student exists.
#### addStudent(StudentBean student)
- Check whether the student's ID already exists.
- Do not add a student with a duplicate ID.
- Return false when the ID already exists.
- Add a new student when the ID is unique.
- Return true after a successful addition.

Keep student lookup and duplicate-checking logic inside this class.

 **3. `SearchStudentAction.java`** 

Complete:

```
execute(HttpServletRequest request)

```

The Action must:

- Read the studentId request parameter.
- Convert it to an integer.
- Search for the student using StudentService.
- Store the returned student as the request attribute:

```
student

```

when a match is found.

- Store:

```
Student not found

```

in the request attribute:

```
message

```

when no matching student exists.

- Return:

```
result.jsp

```

as the View.

 **4. `AddStudentAction.java`** 

Complete:

```
execute(HttpServletRequest request)

```

The Action must:

- Read the submitted: id name course
- Convert the submitted ID to an integer.
- Create a StudentBean using the submitted values.
- Pass the bean to StudentService.addStudent().

If the student is added successfully:

- Store the added bean in the request attribute:

```
student

```

If the ID already exists:

- Store:

```
Student ID already exists

```

in the request attribute:

```
message

```

Return:

```
result.jsp

```

as the View.

 **5. `StudentController.java`** 

Complete the request-routing logic inside the Servlet.

The Controller must:

- Read the request parameter:

```
action

```

- Create a SearchStudentAction when:

```
action=search

```

- Create an AddStudentAction when:

```
action=add

```

- Use the existing shared StudentService instance when creating either Action.
- Handle unsupported action values without performing add or search logic directly.
- Execute the selected Action.
- Obtain the View returned by execute().
- Forward the same request and response to that View.

The Controller must only coordinate request flow. Student searching and addition logic must remain outside the Controller.

 **6. `result.jsp`** 

Complete the View using  **JSP Expression Language (EL)**.

Display the following properties from the `student` request attribute:

```
id
name
course

```

Also display the value of the `message` request attribute when present.

Do not place:

- Student lookup logic
- Duplicate checking
- Student creation logic
- Java scriptlets

inside `result.jsp`.

 **Check the output** 

```
curl -s "http://localhost:8080/student-action-mvc-lab/student?action=search&studentId=101"

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-28T15:39:38.668Z  

```cpp
<h2>Result</h2>

<p>ID: ${student.id}</p>
<p>Name: ${student.name}</p>
<p>Course: ${student.course}</p>

<p>\${message}</p>

<a href="index.jsp">Back</a>

</body>
</html>
```

---

[View on CodeChef](https://www.codechef.com/problems/JBEANSLAB03)