# DAOLAB02

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Lab - Course Management Using DAO Pattern

A college application manages course records stored in a SQLite database.

Each course contains:

- id - unique course ID
- name - course name
- credits - number of credits

The project files and database are already provided.

Complete the missing code using the  **Entity–DAO–Service architecture**.

The application must support:

- Adding a course.
- Finding a course by ID.
- Retrieving all courses.
- Updating a course.
- Deleting a course.

The responsibilities must remain separated:

- Course represents the data.
- CourseDAO defines persistence operations.
- CourseDAOImpl contains JDBC and SQL logic.
- CourseService contains validation and business logic.
- Main interacts with the application through CourseService.

A course is valid only if:

- id is greater than 0.
- name is not null or empty.
- credits is between 1 and 6.

Invalid courses must not be added or updated.

 **Database** 
A SQLite database named `courses.db` is already provided.
It contains an initially empty `courses` table:

```
CREATE TABLE courses (
    id INTEGER PRIMARY KEY,
    name TEXT NOT NULL,
    credits INTEGER NOT NULL
);

```

You do not need to create or modify the database structure.

#### TASK

Complete the missing sections of the provided code.
You must:

- Complete the constructor and getter/setter methods in Course.java.
- Implement all CRUD operations in CourseDAOImpl.
- Use PreparedStatement for database operations.
- Convert database rows into Course objects.
- Use try-with-resources for JDBC resources.
- Implement course validation inside CourseService.
- Allow addCourse() and updateCourse() only when the course is valid.
- Make CourseService communicate with persistence through the CourseDAO interface.
- Keep all SQL and JDBC code inside CourseDAOImpl.

 **Expected Output** 

```
102 | Database Systems | 3
102 | Advanced Database Systems | 5

```

The course with ID `103` is not inserted because `8` credits violates the service-layer validation rule.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:10:08.502Z  

```cpp
        courseDAO.addCourse(course);
        return true;
    }

    public Course getCourseById(int id) {
        return courseDAO.getCourseById(id);
    }

    public List<Course> getAllCourses() {
        return courseDAO.getAllCourses();
    }

    public boolean updateCourse(Course course) {
        if (!isValidCourse(course)) {
            return false;
        }

        courseDAO.updateCourse(course);
        return true;
    }

    public void deleteCourse(int id) {
        courseDAO.deleteCourse(id);
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/DAOLAB02)