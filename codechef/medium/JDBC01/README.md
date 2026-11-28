# JDBC01

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Load JDBC Driver

You are provided with a Java file named `Practice.java`. The SQLite JDBC driver is already included in the project's classpath.

 **Task** 

Write a Java program that:

- Loads the SQLite JDBC driver using Class.forName().
- Connects to an in-memory SQLite database using: jdbc:sqlite::memory:
- Uses the established connection to retrieve database metadata.
- Prints: Driver Loaded after the JDBC driver is loaded successfully. The JDBC driver name obtained from DatabaseMetaData. Connection Successful if the connection is established successfully.
- Uses try-with-resources to ensure that the database connection is automatically closed.
- Handles: ClassNotFoundException if the JDBC driver cannot be loaded. SQLException if the database connection or metadata retrieval fails.
### Expected Output

The exact JDBC driver name may depend on the installed driver version, but the output should follow this structure:

```
Driver Loaded
SQLite JDBC
Connection Successful

```

### Requirements
- The SQLite driver must be loaded explicitly using Class.forName().
- Do not manually instantiate the JDBC driver class.
- Do not hardcode the driver name printed on the second line; retrieve it using DatabaseMetaData.
- The program must terminate gracefully if an exception occurs.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-28T16:18:46.284Z  

```cpp
Type 2 drivers use native database libraries and therefore depend on the client environment.

Type 4 drivers are pure Java drivers that communicate directly with the database, making them more portable and commonly preferred.
```

---

[View on CodeChef](https://www.codechef.com/problems/JDBC01)