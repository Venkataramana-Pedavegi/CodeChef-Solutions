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