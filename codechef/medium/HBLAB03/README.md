# HBLAB03

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Query Operation - Lab 1

You are given a Hibernate-based application containing an `Employee` entity with the following attributes `id`, `name`, `department`, and `salary`

The Hibernate configuration and entity setup are already provided.

Your task is to complete the method inside `EmployeeQueryService.java` to perform different query operations using  **HQL, Native SQL, named parameters, mutation queries, and the Criteria API**.

Implement the following method:

### Find Employees by Department

Complete:

```
public List<Employee> findByDepartment(
        Session session,
        String department)

```

- Use HQL to return all employees whose department matches the supplied department.
- Use Hibernate's createSelectionQuery() API to execute the HQL SELECT query.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:41:10.971Z  

```cpp
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class EmployeeQueryService {

    public List<Employee> findByDepartment(
            Session session,
            String department) {

        return session
            .createSelectionQuery(
                "from Employee e where e.department = :dept",
                Employee.class
            )
            .setParameter(
                "dept",
                department
            )
            .getResultList();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/HBLAB03)