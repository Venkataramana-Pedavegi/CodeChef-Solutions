# HBLAB02

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Employee Record Lifecycle using Hibernate

Implement CRUD operations on an `Employee` entity while demonstrating the  **transient**,  **managed**, and  **detached**  states of a Hibernate entity.

The `Employee` entity contains:

Field	Type
`id`	`Long`
`name`	`String`
`department`	`String`
`salary`	`double`

Complete the following tasks.

 **1. Configure `Employee.java`** 

- Mark Employee as a Hibernate entity.
- Map it to the employees table.
- Mark id as the primary key.
- Configure id using GenerationType.IDENTITY.

Do not manually assign the employee ID.

 **2. Create and Persist an Employee** 

In `Main.java`, create:

```
Name: Aarav Mehta
Department: Engineering
Salary: 65000.0

```

Before calling `persist()`, verify the lifecycle state using:

```
session.contains(employee)

```

A transient object should not be contained in the session.

Then:

- begin a transaction
- persist the employee
- verify with session.contains(employee) that it is now managed
- commit the transaction
- store the generated employee ID for all later find() and delete operations

 **3. Demonstrate the Detached State** 

Close the session that persisted the employee.

Modify the same object:

```
Department: Platform Engineering
Salary: 72000.0

```

Open a new session and verify:

```
session.contains(employee)

```

returns `false`, because the original object is detached and is not managed by the new session.

 **4. Merge the Detached Employee** 

Begin a new transaction and merge the detached object:

```
Employee managedEmployee = session.merge(employee);

```

`merge()` returns a  **managed instance**  containing the state of the detached object.

The original `employee` object remains detached.

Therefore, verify the managed state using:

```
session.contains(managedEmployee)

```

Do not use `session.contains(employee)` to verify the merge result.

Commit the transaction after `merge()`.

 **5. Read the Employee** 

Using the generated employee ID saved earlier, retrieve the employee with `find()`.

Print:

```
Read: Aarav Mehta | Platform Engineering | 72000.0

```

 **6. Delete the Employee** 

Using the same generated employee ID:

- begin a transaction
- retrieve the employee using find()
- delete it using remove()
- commit the transaction

Then search again using the same ID and verify that the record no longer exists.

 **Required Lifecycle** 

```
New Employee
     ↓
Transient
     ↓ persist()
Managed
     ↓ Session closes
Detached
     ↓ modify
     ↓ merge()
Managed returned instance
     ↓ remove()
Deleted

```

 **Expected Application Output** 

Ignore Hibernate-generated SQL and framework logs.

```
Transient: true
Persistent: true
Detached: true
Persistent after merge: true
Read: Aarav Mehta | Platform Engineering | 72000.0
Exists after delete: false

```

 **Requirements** 

- Use Hibernate Session.
- Verify lifecycle states using Session.contains().
- Use transactions for create, merge/update, and delete operations.
- Commit the transaction containing merge().
- Use persist() to create the employee.
- Use the instance returned by merge() when checking the managed state.
- Use the generated employee ID for subsequent find() and delete operations.
- Use find() to retrieve the employee.
- Use remove() to delete the employee.
- Do not manually assign an employee ID.
- Do not use JDBC statements or manually written SQL.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:39:35.877Z  

```cpp

                transaction.commit();
            }

            // TODO completed: Verify that the Employee no longer exists.
            try (Session session =
                         factory.openSession()) {

                Employee found =
                        session.find(
                                Employee.class,
                                employee.getId()
                        );

                System.out.println(
                        "Exists after delete: " +
                        (found != null)
                );
            }

        } finally {
            HibernateUtil.shutdown();
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/HBLAB02)