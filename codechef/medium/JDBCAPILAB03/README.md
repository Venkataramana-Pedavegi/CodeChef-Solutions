# JDBCAPILAB03

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Retrieve Employee Data

Develop a Java program that interacts with an SQLite database to retrieve and analyze student records.

The SQLite database contains a `students` table with the following columns:

- student_id
- name
- grade_level
### Task

Write a Java program that:

- Connects to the SQLite database school.db.
- Retrieves all student records from the students table, ordered by student_id in ascending order.
- Displays each student's ID, name, and grade level in a structured format.
- While traversing the ResultSet: Count the total number of students. Count how many students belong to each grade level.
- After displaying all records, print: The total number of students. The number of students in each grade level encountered in the ResultSet.
- If the table contains no records, print: No students found
- Use try-with-resources so that ResultSet, Statement, and Connection are automatically closed in the correct reverse order.
### Expected Output
Student ID	Name	Grade Level
101	Emma	10
102	Liam	11
103	Sophia	12

 **Total Students:**  3

 **10:**  1

 **11:**  1

 **12:**  1

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-28T16:28:44.889Z  

```cpp
                    studentId + " | " + name + " | " + gradeLevel
                );

                totalStudents++;

                gradeCounts.put(
                    gradeLevel,
                    gradeCounts.getOrDefault(gradeLevel, 0) + 1
                );

            } while (rs.next());

            System.out.println("Total Students: " + totalStudents);

            for (Map.Entry<String, Integer> entry : gradeCounts.entrySet()) {
                System.out.println(
                    entry.getKey() + ": " + entry.getValue()
                );
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/JDBCAPILAB03)