# SPRLAB01

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Configure Spring Modules for a Student Portal

A Student Portal project requires three Spring features:

- Spring container support for Dependency Injection
- Spring JDBC support for database operations
- Spring MVC support for web request handling

The Java source file is already provided. However, the Maven dependencies required for these Spring modules have not been configured.

### Your Task

You have to modify only:

`SpringArchitectureLab/pom.xml`

In the `<dependencies>` section of `pom.xml`:

- Add the Spring dependency that provides ApplicationContext.
- Add the Spring dependency that provides JdbcTemplate.
- Add the Spring dependency that provides ModelAndView.
- Use the existing ${spring.version} property as the version for all three dependencies.

Do not modify `ModuleCheck.java`.

 **The project must compile successfully after completing `pom.xml`.** 

 **Expected Output** 

After configuring the required Spring dependencies correctly, Maven should compile the project successfully.

The terminal output should end with:

```
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:58:43.371Z  

```cpp
Spring Framework simplifies application development by managing objects and their dependencies, reducing the need for manual configuration and making applications easier to maintain.

Its key concepts are:

1. **Dependency Injection (DI):** Spring provides objects with their required dependencies instead of requiring them to create those dependencies themselves. This reduces tight coupling.
2. **Spring Beans:** Beans are objects created and managed by the Spring IoC container. Spring handles their configuration, dependencies, and lifecycle.
3. **Aspect-Oriented Programming (AOP):** Spring separates common functionality such as logging and security checks from business logic, reducing code duplication.

These concepts help developers build applications that are modular, loosely coupled, easier to test, and maintainable.
```

---

[View on CodeChef](https://www.codechef.com/problems/SPRLAB01)