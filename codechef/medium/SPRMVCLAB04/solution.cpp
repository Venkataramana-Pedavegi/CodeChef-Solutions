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