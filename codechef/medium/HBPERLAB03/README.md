# HBPERLAB03

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Configure Employee Entity Using Hibernate

An employee management application uses Hibernate to store employee information in a relational database.

The `Employee` class already contains all required fields, constructors, getters, and setters. However, its persistence mapping is incomplete.

Your task is to complete the annotation mapping in `Employee.java` using JPA and Hibernate annotations.

 **Task** 

Configure `Employee.java` according to the following requirements:

- Mark Employee as a persistent entity.
- Map the entity to the database table:

```
employees

```

- Configure id as the primary key.
- Configure id to use the database identity generation strategy.
- Configure name as a persistent column that does not allow NULL.
- Map department to the database column:

```
department_name

```

- Store EmployeeStatus values using their enum names instead of ordinal numbers.

For example:

```
ACTIVE
INACTIVE
ON_LEAVE

```

must be stored as strings.

- Configure createdAt so Hibernate automatically assigns its value when a new employee is inserted.
- Configure updatedAt so Hibernate automatically assigns its value when the employee is inserted and updates it whenever the employee is modified.
- Ensure temporaryScore is used only in the Java application and is not persisted in the database.
- Mark Employee as cacheable.
- Configure the entity to use Hibernate's READ_WRITE second-level cache concurrency strategy.

 **Important Rules** 

- Do not manually assign values to createdAt or updatedAt.
- Do not modify the field names.
- Do not modify the constructors.
- Do not modify the getters or setters.
- Do not modify EmployeeStatus.
- Only complete the annotation mapping in Employee.java.

The required annotations include:

```
@Entity
@Table
@Id
@GeneratedValue
@Column
@Enumerated
@Transient
@Cacheable
@CreationTimestamp
@UpdateTimestamp
@Cache

```

 **Expected Output** 

When the entity is mapped correctly and the provided application is executed, the terminal output should include values similar to:

```
Employee ID: 1
Status: ACTIVE
Created At: 2026-10-07T12:17:56.985292Z
Updated At: 2026-10-07T12:17:57.366860Z

```

The exact timestamp values may differ on each run.

Hibernate may also print informational log messages before or after the application output, such as database connection or DDL execution logs. These logs are normal and are not part of the required result.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:56:13.396Z  

```cpp
    public void setStatus(
            EmployeeStatus status) {

        this.status = status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public int getTemporaryScore() {
        return temporaryScore;
    }

    public void setTemporaryScore(
            int temporaryScore) {

        this.temporaryScore =
            temporaryScore;
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/HBPERLAB03)