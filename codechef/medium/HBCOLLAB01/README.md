# HBCOLLAB01

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Collection Mapping - Lab 1

A learning platform maintains a list of programming skills for each student. A student can have multiple skills, but duplicate skills must not be stored.

For example, if the following skills are added to a student:

```
Java
Hibernate
Java
SQL

```

The student's collection should contain only three unique skills: `Java`, `Hibernate`, and `SQL`.

The application uses Hibernate ORM to manage student records. The provided `Student.java` already contains a `Set<String>` named `skills`, but its collection mapping is incomplete.

Your task is to configure the `skills` field using JPA annotations so that Hibernate stores the student's skills in a separate database table.

 **Requirements** 

In `Student.java` File, complete the TODO section immediately above the `skills` field.

- Add the @ElementCollection annotation to map skills as a collection of basic string values.
- Add the @CollectionTable annotation with the table name student_skills.
- Configure @JoinColumn inside @CollectionTable to use student_id as the foreign key column referencing the student's primary key.
- Add the @Column annotation with the name skill to specify where each skill value is stored.
- Add the required imports from jakarta.persistence.

The resulting database structure must use:

- students: Stores student records with their IDs and names.
- student_skills: Stores individual skill values, using student_id to associate each skill with its student and skill to store the skill name.

 **Important Instructions** 

- Modify only the TODO section and add the necessary imports in Student.java.
- Do not change the existing Set<String> declaration or its HashSet initialization.
- Do not modify the constructors, getters, setters, ID mapping, or addSkill() method.
- Do not modify Main.java or HibernateUtil.java.
- Do not create any additional entity classes or database tables manually.
- Duplicate skills must be eliminated through the existing Set<String> collection.

 **Expected Output** 

```
Unique skills: 2

```

 **Explanation** 

The provided `Main.java` creates a student named `Aarav` and adds three skills:

```
Java
Hibernate
Java

```

Since `skills` is a `Set<String>`, the duplicate `Java` entry is automatically eliminated.

Hibernate persists the student and their skills into the corresponding database tables. The application then retrieves the student in a new session and prints the number of unique skills.

Therefore, the expected output is `Unique skills: 2`.

Additional Hibernate initialization messages or SQL logs may appear depending on the logging configuration.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:45:22.757Z  

```cpp

    public String getName() {
        return name;
    }

    public Set<String> getSkills() {
        return skills;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSkills(Set<String> skills) {
        this.skills = skills;
    }

    public void addSkill(String skill) {
        skills.add(skill);
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/HBCOLLAB01)