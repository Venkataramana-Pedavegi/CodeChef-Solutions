# HBLAB05

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Query Operation - Lab 3

You are given a Hibernate-based application containing an `Employee` entity with the following attributes `id`, `name`, `department`, and `salary`

The Hibernate configuration and entity setup are already provided.

Your task is to complete the method inside `EmployeeQueryService.java`.

#### Find Employees using Native SQL

Complete:

```
public List<Employee> findByMinimumSalaryNative(
        Session session,
        double minimumSalary)

```

Use  **Native SQL**  to retrieve employees whose salary is greater than `minimumSalary`.

Requirements:

- Query the employees table.
- Use the named parameter :minSalary.
- Map the result to Employee objects.
- Return the matching employees.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:42:37.316Z  

```cpp
import jakarta.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class EmployeeQueryService {

    public List<Employee> findByMinimumSalaryNative(
            Session session,
            double minimumSalary) {

        return session
            .createNativeQuery(
                "SELECT * FROM employees " +
                "WHERE salary > :minSalary",
                Employee.class
            )
            .setParameter(
                "minSalary",
                minimumSalary
            )
            .getResultList();
    }

}
```

---

[View on CodeChef](https://www.codechef.com/problems/HBLAB05)