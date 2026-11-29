# HBPERLAB01

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Observe Hibernate First-Level Cache

A student management application uses Hibernate to retrieve student records from a database.

Hibernate automatically maintains a  **first-level cache**  for each `Session`. When an entity is loaded, Hibernate keeps the managed object inside that session. If the same entity is requested again using the same session, Hibernate returns the same managed Java object.

The first-level cache belongs only to that `Session`. A different session has a separate first-level cache, so retrieving the same database record from another session creates a different managed Java object.

### Task

Complete the `observeCache(long studentId)` method in `CacheDemo.java`.

Your method must:

- Open a Hibernate Session using:

```
HibernateUtil.getSessionFactory().openSession();

```

- Retrieve the student with the given studentId.
- Retrieve the same student again using the same session.
- Compare both references using == and store the result in:

```
sameSessionInstance

```

- Close the first session.
- Open a second Hibernate Session.
- Retrieve the student with the same studentId.
- Compare this object with the object retrieved from the first session using == and store the result in:

```
sameAcrossSessions

```

- Close the second session.
- Return a CacheResult containing:
- sameSessionInstance — whether both retrievals from the first session return the same Java object.
- sameAcrossSessions — whether the object retrieved from the second session is the same Java object as the one retrieved from the first session.
### Expected Result

For an existing student:

```
Same session instance: true
Same across sessions: false

```

This demonstrates that:

- repeated retrievals of the same entity within one Hibernate Session use the same managed instance;
- the first-level cache is not shared across different Hibernate sessions.
### Important
- Use Java reference comparison with ==.
- Use two separate Hibernate sessions.
- Close both sessions after use.
- Do not configure or use a second-level cache in this lab.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:54:04.197Z  

```cpp
            // using studentId.
            third =
                secondSession.get(
                    Student.class,
                    studentId
                );

            // Compare this object with the object
            // retrieved from the first Session.
            sameAcrossSessions =
                first != null &&
                third != null &&
                first == third;

        } finally {
            // Close the second Session.
            secondSession.close();
        }

        return new CacheResult(
            sameSessionInstance,
            sameAcrossSessions
        );
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/HBPERLAB01)