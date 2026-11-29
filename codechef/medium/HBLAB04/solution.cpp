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