# HBLAB04

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Query Operation - Lab 2

You are given a Hibernate-based application containing an `Employee` entity with the following attributes `id`, `name`, `department`, and `salary`

The Hibernate configuration and entity setup are already provided.

Your task is to complete the method inside `EmployeeQueryService.java`

### Find High-Paid Employees

Complete:

```
public List<Employee> findHighPaidEmployees(
        Session session,
        String department,
        double minimumSalary)

```

Return all employees who:

- belong to the supplied department, and
- have a salary greater than minimumSalary.

Requirements:

- Use HQL.
- Use named parameters :dept and :minSalary.
- Sort the result by salary in descending order.
- Return the matching employees.
- Use Hibernate's createSelectionQuery() API to execute the HQL SELECT query.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:41:54.140Z  

```cpp
    public List<Employee> findHighPaidEmployees(
            Session session,
            String department,
            double minimumSalary) {

        return session
            .createSelectionQuery(
                "from Employee e " +
                "where e.department = :dept " +
                "and e.salary > :minSalary " +
                "order by e.salary desc",
                Employee.class
            )
            .setParameter(
                "dept",
                department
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

[View on CodeChef](https://www.codechef.com/problems/HBLAB04)