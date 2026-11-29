# SPRMVCLAB04

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Lab - Employee Directory Using Spring MVC

An Employee Directory application allows users to view employee records, add new employees, and delete existing employee records through a web interface.

The application uses  **Spring MVC**  to handle HTTP requests and communicate with the service layer.

Your task is to complete the provided `EmployeeController` class using appropriate  **Spring MVC annotations and constructor-based dependency injection**.

 **What You Need to Implement** 

Modify only the following file:

`SpringMVCLab3/src/main/java/com/springmvc/controller/EmployeeController.java`

 **1. REST Controller Configuration** 

- Configure EmployeeController as a Spring REST controller.
- Set /api/employees as the base request path for all endpoints in the controller.

 **2. Constructor Dependency Injection** 

- Initialize the provided EmployeeService dependency through the constructor.
- Store the dependency in the existing service field.

 **3. Retrieve All Employees — `getEmployees()`** 

- Configure getEmployees() to handle GET /api/employees.
- Return all employees retrieved from EmployeeService.

 **4. Add an Employee — `addEmployee(Employee employee)`** 

- Configure addEmployee(Employee employee) to handle POST /api/employees.
- Read the employee data from the HTTP request body using @RequestBody.
- Pass the employee to EmployeeService and return the employee added by the service.

 **5. Delete an Employee — `deleteEmployee(int id)`** 

- Configure deleteEmployee(int id) to handle DELETE /api/employees/{id}.
- Extract the employee ID from the URL using @PathVariable.
- Pass the ID to EmployeeService and return the result produced by the service.

 **API Endpoints** 

HTTP Method	Endpoint	Description
GET	`/api/employees`	Retrieve all employees
POST	`/api/employees`	Add a new employee
DELETE	`/api/employees/{id}`	Delete an employee by ID

 **Application Request Flow** 

The completed application follows this request-processing flow:

`Browser → Frontend :3000 → DispatcherServlet → EmployeeController → EmployeeService → HTTP Response → Frontend`

 **Important Notes** 

- Modify only EmployeeController.java.
- Preserve the existing class names, method names, method signatures, and package structure.
- Use the provided EmployeeService for all employee operations.
- Do not modify any other file in the project.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T15:20:47.102Z  

```cpp
            employeeService;
    }

    @GetMapping
    public List<Employee> getEmployees() {
        return employeeService
            .getEmployees();
    }

    @PostMapping
    public Employee addEmployee(
            @RequestBody Employee employee) {

        return employeeService
            .addEmployee(employee);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(
            @PathVariable("id") int id) {

        return employeeService
            .deleteEmployee(id);
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/SPRMVCLAB04)