# HBLAB06

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Query Operation - Lab 4

You are given a Hibernate-based application containing an `Employee` entity with the following attributes `id`, `name`, `department`, and `salary`

The Hibernate configuration and entity setup are already provided.

Your task is to complete the methods inside `EmployeeQueryService.java`.

### Update Employee Salary

Complete:

```
public int updateSalary(
        Session session,
        Long employeeId,
        double newSalary)

```

Update the salary of the employee whose id is `employeeId`.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:43:33.911Z  

```cpp
        Transaction transaction =
            session.beginTransaction();

        int affected =
            session.createMutationQuery(
                "update Employee e " +
                "set e.salary = :salary " +
                "where e.id = :id"
            )
            .setParameter(
                "salary",
                newSalary

            double newSalary) {
            Long employeeId,
public class EmployeeQueryService {

    public int updateSalary(
            Session session,

import org.hibernate.Session;
import org.hibernate.Transaction;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;


import java.util.List;

package com.hibernate.lab;
```

---

[View on CodeChef](https://www.codechef.com/problems/HBLAB06)