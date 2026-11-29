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