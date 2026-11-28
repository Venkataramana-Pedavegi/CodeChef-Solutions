# JDBCAPILAB02 - Rating 1250

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Display Course Names

You are given details of `N` courses through standard input. Each course contains:

- course_id
- course_name
- credits

Write a Java program using JDBC and SQLite to store the courses in a database and generate a course summary.

### Task

Your program must:

- Connect to the SQLite database:

```
jdbc:sqlite:courses.db

```

- Create the courses table if it does not already exist:

```
course_id INTEGER PRIMARY KEY
course_name TEXT
credits INTEGER

```

- Remove any existing records before inserting the new input data.
- Read N course records from standard input.
- Insert each course using PreparedStatement and executeUpdate().
- Retrieve all courses using Statement and executeQuery(), ordered by course_id.
- While traversing the ResultSet: Display every course. Count the total number of courses. Calculate the total credits. Find the course with the highest credits. If multiple courses have the same highest credits, select the one appearing first in the retrieved result.
- If N = 0, print:

```
No courses found

```

- Use try-with-resources for all JDBC resources.
- Handle database errors using SQLException.
### Expected Output
Course ID	Course Name	Credits
1	Mathematics	4
2	Physics	3
3	Computer Science	5
4	Biology	3

 **Total Courses:**  4

 **Total Credits:**  15

 **Highest Credit Course:**  Computer Science

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-28T16:27:42.474Z  

```cpp

                totalCourses++;
                totalCredits += credits;

                if (credits > highestCredits) {
                    highestCredits = credits;
                    highestCreditCourse = courseName;
                }
            }

            if (totalCourses == 0) {
                System.out.println("No courses found");
            } else {
                System.out.println("Total Courses: " + totalCourses);
                System.out.println("Total Credits: " + totalCredits);
                System.out.println(
                    "Highest Credit Course: " + highestCreditCourse
                );
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/JDBCAPILAB02)