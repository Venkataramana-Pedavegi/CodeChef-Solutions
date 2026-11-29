# JSWINGJDBC04 - Rating 1350

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Employee Record Manager Using Java Swing and JDBC

A company requires a Java Swing desktop application to manage employee records stored in a relational database using JDBC.

Each employee has the following details:

- Employee ID
- Name
- Department
- Salary

The application must allow users to add employees, search for existing records, update employee salaries, and delete employee records through a Swing interface.

### Task

Complete only the following two files:

- EmployeeRepository.java — Implement database operations using JDBC.
- EmployeeManagerPanel.java — Implement the Swing interface and employee management operations.

The `Employee` class, database table initialization, Swing components, button event listeners, and getter methods are already provided.

 **Do not modify the remaining files.** 

### 1. EmployeeRepository.java — Database Operations

Implement the following methods using JDBC and `PreparedStatement`.

 **`save(Employee employee)`** 

Insert a new employee into the `employees` table using the employee's ID, name, department, and salary.

- Employee IDs must be unique.
- Do not overwrite an existing employee record.

 **`findById(String employeeId)`** 

Retrieve an employee by employee ID.

- Return the matching Employee object if found.
- Return null if no employee exists with the given ID.

 **`updateSalary(String employeeId, double salary)`** 

Update only the salary of the employee with the specified employee ID.

- The employee's ID, name, and department must remain unchanged.

 **`deleteById(String employeeId)`** 

Delete the employee record matching the specified employee ID.

 **`count()`** 

Return the total number of employee records stored in the database.

### 2. EmployeeManagerPanel.java — Swing Interface

Implement the following methods using the already provided Swing components and `EmployeeRepository` object.

### buildForm()

Create a Swing form containing:

- Employee ID, Name, Department, and Salary input fields.
- Add Employee, Search, Update Salary, and Delete buttons.
- A status label displaying the result of each operation.

All the existing components must be added to the panel. Any suitable Swing layout may be used.

### addEmployee()

Read the Employee ID, Name, Department, and Salary fields.

 **Validation:** 

- Trim leading and trailing whitespace from all input fields.
- If any field is empty or contains only whitespace, display All fields are required.
- Salary must be a valid, finite, non-negative number. A salary of 0 is allowed.
- If salary is invalid or negative, display Salary must be a non-negative number.
- If the Employee ID already exists, reject the insertion and display Employee ID already exists.

If all inputs are valid, create an `Employee` object and save it using `repository.save()`.

On successful insertion, display `Employee added successfully`.

For any other database error, display `Database error`.

### searchEmployee()

Read and trim the Employee ID from `idField`.

- If the Employee ID is empty, display Employee ID is required.
- Search using repository.findById(employeeId).
- If no matching employee exists, display Employee not found.

If the employee is found, populate:

- nameField with the employee's name.
- departmentField with the employee's department.
- salaryField with the employee's salary.

Then display `Employee found`.

If a database error occurs, display `Database error`.

### updateEmployeeSalary()

Read and trim the Employee ID and Salary fields.

- If the Employee ID is empty, display Employee ID is required.
- If salary is empty, non-numeric, negative, or not finite, display Salary must be a non-negative number.
- Check whether the employee exists using repository.findById(employeeId).
- If no matching employee exists, display Employee not found.

Otherwise, update the salary using:

```
repository.updateSalary(employeeId, salary);

```

On success, display `Salary updated`.

 **Only the salary must be updated.**  The employee's ID, name, and department must remain unchanged. The Name and Department fields are not required for this operation.

If a database error occurs, display `Database error`.

### deleteEmployee()

Read and trim the Employee ID.

- If the Employee ID is empty, display Employee ID is required.
- Check whether the employee exists using repository.findById(employeeId).
- If no matching employee exists, display Employee not found.

Otherwise, delete the employee using `repository.deleteById(employeeId)`.

After successful deletion:

- Clear the Name field.
- Clear the Department field.
- Clear the Salary field.
- Keep the Employee ID field unchanged.

Display `Employee deleted`.

If a database error occurs, display `Database error`.

### Expected Output

The application must display a functional Swing interface that supports all four employee management operations.

The status label must display the following  **exact messages**.

Condition	Status message
Missing field while adding	`All fields are required`
Missing Employee ID while searching, updating, or deleting	`Employee ID is required`
Invalid or negative salary	`Salary must be a non-negative number`
Duplicate Employee ID	`Employee ID already exists`
Successful addition	`Employee added successfully`
Successful search	`Employee found`
Employee does not exist	`Employee not found`
Successful salary update	`Salary updated`
Successful deletion	`Employee deleted`
Other database error	`Database error`
### Important Requirements
- Use JDBC PreparedStatement for all database operations.
- The employees table and repository constructor are already provided.
- Salary must be a finite, non-negative number; 0 is valid.
- Reject duplicate Employee IDs without modifying existing records.
- Perform input validation before database modifications.
- Do not modify employee records when validation fails.
- Use the exact status messages specified above.
- Preserve all existing method names, signatures, Swing fields, buttons, and getter methods.
- Do not modify the provided files other than EmployeeRepository.java and EmployeeManagerPanel.java.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T13:56:14.527Z  

```cpp
    }

    public int count()
            throws SQLException {

        String sql =
                "SELECT COUNT(*) FROM employees";

        try (
                Connection connection =
                        DriverManager.getConnection(url);

                PreparedStatement statement =
                        connection.prepareStatement(sql);

                ResultSet result =
                        statement.executeQuery()
        ) {

            result.next();

            return result.getInt(1);
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/JSWINGJDBC04)