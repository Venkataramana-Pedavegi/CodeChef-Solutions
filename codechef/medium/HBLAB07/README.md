# HBLAB07

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Query Operation - Lab 5

You are given a Hibernate-based application containing an `Employee` entity with the following attributes `id`, `name`, `department`, and `salary`

The Hibernate configuration and entity setup are already provided.

Your task is to complete the methods inside `EmployeeQueryService.java`.

### Search Employees using Criteria API

Complete:

```
public List<Employee> searchEmployees(
        Session session,
        String department,
        double minimumSalary)

```

Use the  **Criteria API**  to return employees who:

- belong to the supplied department, and
- have a salary greater than minimumSalary.

Your implementation must use:

```
CriteriaBuilder
CriteriaQuery<Employee>
Root<Employee>
equal()
greaterThan()
and()

```

Execute the Criteria query and return the matching employees.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:44:16.451Z  

```cpp
            );

        query.select(employee)
            .where(
                builder.and(
                    builder.equal(
                        employee.get(
                            "department"
                        ),
                        department
                    ),
                    builder.greaterThan(
                        employee.<Double>get(
                            "salary"
                        ),
                        minimumSalary
                    )
                )
            );

        return session
            .createSelectionQuery(query)
            .getResultList();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/HBLAB07)