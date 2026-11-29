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