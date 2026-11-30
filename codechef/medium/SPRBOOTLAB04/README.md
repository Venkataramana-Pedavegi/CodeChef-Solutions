# SPRBOOTLAB04

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Lab - Student Persistence with Spring Data JPA

Build the persistence layer of a Spring Boot  **Student Management**  application using Spring Data JPA and H2.

Complete only the following files:

 **1. `Student.java`** 

- Mark the class as a JPA entity.
- Mark id as the primary key.
- Configure id to be generated automatically.

 **2. `StudentRepository.java`** 

- Extend JpaRepository<Student, Long>.
- Add a derived query method: Optional<Student> findByName(String name);

 **3. `StudentService.java`**  Implement:

- saveStudent() using repository.save()
- getAllStudents() using repository.findAll()
- getStudentById() using repository.findById()
- findByName() using the repository derived query
- deleteStudent() using repository.deleteById()

 **4. `application.properties`**  Configure:

- H2 database URL
- H2 driver
- username
- Hibernate schema generation using spring.jpa.hibernate.ddl-auto=update

Do not modify the other provided files.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-30T08:05:47.701Z  

```cpp
server.port=8080
spring.main.web-application-type=servlet

spring.datasource.url=jdbc:h2:mem:studentdb
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
```

---

[View on CodeChef](https://www.codechef.com/problems/SPRBOOTLAB04)