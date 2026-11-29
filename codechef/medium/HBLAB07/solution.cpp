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