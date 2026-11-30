# SPRBOOTLAB03

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Lab - Reliable Student API

A Spring Boot Student Management application allows users to create student records and retrieve existing students using REST APIs.

The application must handle invalid input and missing student records without returning default server error pages.

For example:

- A student cannot be created with a missing or blank name.
- A student cannot be created with a missing, blank, or invalid email address.
- Searching for a student ID that does not exist must return an appropriate error response.

The application already contains the required classes, but some validation, service, and exception-handling logic is incomplete.

Your task is to  **complete the TODO sections in four Java files**  so the API validates incoming requests, retrieves student records, and returns consistent error responses using the provided `ApiError` class.

 **Requirements** 

 **1. StudentRequest.java - Validate Student Details** 

The `StudentRequest` class contains two fields:

- name: Stores the student's name.
- email: Stores the student's email address.

Complete the TODO sections using Jakarta Bean Validation annotations.

 **Name Validation** 

The `name` field must:

- Not be null.
- Not be an empty string ("").
- Not contain only whitespace characters.

 **Email Validation** 

The `email` field must:

- Not be null.
- Not be empty or contain only whitespace.
- Follow a valid email address format.

Both fields must satisfy their validation rules before a student record is created.

Do not modify the existing getters, setters, or field types.

 **2. StudentController.java - Validate Incoming Requests** 

The `StudentController` class already contains the following endpoints:

- POST /students: Creates a student.
- GET /students/{id}: Retrieves a student by ID.

Complete the TODO sections in the `createStudent()` method.

 **Required Behavior** 

- Configure the request parameter to accept a JSON request body and trigger validation of the StudentRequest object.
- If validation succeeds, call StudentService.create() with the received request.
- Return the created Student object in the response body.
- Return HTTP status 201 CREATED when a student is successfully created.
- If validation fails, the request must be handled by the global exception handler and return HTTP status 400 BAD_REQUEST.

Keep the existing `getStudent()` method unchanged.

 **3. StudentService.java - Retrieve Students by ID** 

The `StudentService` class stores student records in an existing in-memory `Map<Integer, Student>` named `students`.

Complete the `findById(int id)` method.

 **Required Behavior** 

- Search the existing students map using the provided id.
- If the student exists, return the corresponding Student object.
- If no student exists with that ID, throw the provided StudentNotFoundException.
- Do not return null when a student is not found.

Do not modify the existing `create()` method, student collection, or ID generation logic.

 **4. GlobalExceptionHandler.java - Handle API Errors** 

The `GlobalExceptionHandler` class must handle exceptions raised during API requests.

Complete the TODO sections to:

 **a. Handle StudentNotFoundException** 

- Register the class as a global REST exception handler.
- Add a handler for StudentNotFoundException.
- Return HTTP status 404 NOT_FOUND.
- Return an ApiError object containing a message indicating that the requested student was not found.
- Use the existing ApiError class to construct the response.

 **b. Handle MethodArgumentNotValidException** 

- Add a handler for MethodArgumentNotValidException.
- Return HTTP status 400 BAD_REQUEST.
- Return an ApiError object containing validation failure details.
- Include information identifying the invalid fields and their validation error messages, using the structure supported by the provided ApiError class.

The exception handlers must return JSON error responses rather than default server error pages.

 **Important Instructions** 

- Modify only StudentRequest.java, StudentController.java, StudentService.java, and GlobalExceptionHandler.java.
- Complete the existing TODO sections and add the required imports.
- Use Jakarta Bean Validation for request validation.
- Use Spring's exception-handling mechanism to return the required HTTP status codes.
- Use the existing ApiError class for error responses.
- Use the existing StudentNotFoundException class when a student is missing.
- Do not modify existing class names, field types, or method signatures.
- Do not modify Student.java, ApiError.java, or StudentNotFoundException.java.
- Do not modify pom.xml, application.properties, or other project files.
- Do not create additional controllers, services, or exception classes.
- Do not return null for missing students or use default server error pages for the two specified error conditions.

The completed application must successfully create valid student records, reject invalid requests, retrieve existing students, and return the required HTTP status codes with consistent `ApiError` responses.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-30T16:18:15.928Z  

```cpp
        if (student == null) {

        Student student = students.get(id);
    public Student findById(int id) {

    }
        return student;


        students.put(nextId, student);
        nextId++;
        );
                request.getEmail()
                nextId,
                request.getName(),

    public Student create(StudentRequest request) {
        Student student = new Student(
    private final Map<Integer, Student> students = new HashMap<>();
    private int nextId = 1;
public class StudentService {


@Service
import java.util.Map;
import java.util.HashMap;


import org.springframework.stereotype.Service;
package com.apireliability;
```

---

[View on CodeChef](https://www.codechef.com/problems/SPRBOOTLAB03)