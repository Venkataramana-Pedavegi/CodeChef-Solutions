# SPRBOOTLAB02

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Lab- Startup Data Loading and Application Logging

A Spring Boot  **Course Management**  application allows users to search for available courses.

When the application starts, it must automatically load two courses: `Java` and `Spring Boot`.

The application must also use logging to record when course data is loaded and when users search for courses.

The project already contains the required classes, but the startup data loading and logging configuration are incomplete.

Your task is to  **complete the TODO sections in `CourseDataLoader.java`, `CourseService.java`, and `application.properties`**.

 **Requirements** 

 **1. CourseDataLoader.java - Load Courses at Startup** 

The `CourseDataLoader` class is already registered as a Spring component and contains a `CourseStore` dependency and an SLF4J logger.

Complete the TODO sections to:

- Make CourseDataLoader implement the CommandLineRunner interface.
- Override the run(String... args) method.
- Inside run(), log the following message at the INFO level before adding courses: Loading initial course data
- Add the following two course names to the existing course collection in CourseStore: Java Spring Boot
- After adding both courses, log the following message at the INFO level: Initial course data loaded successfully

The two courses must be loaded automatically when the Spring Boot application starts, before the user begins searching.

Do not modify the existing constructor, logger declaration, or Spring annotations.

 **2. CourseService.java - Log Course Searches** 

The `CourseService` class contains a method:

`boolean findCourse(String name)`

This method searches for a course in the existing course collection and returns `true` if the course exists or `false` otherwise.

Complete the TODO sections to:

- Add an SLF4J logger to the CourseService class.
- Before searching for a course, log the following message at the DEBUG level: Searching for course <name>
- If the course is found, log the following message at the INFO level: Course <name> found
- If the course is not found, log the following message at the WARN level: Course <name> not found

Replace `<name>` with the course name passed to `findCourse()`.

Keep the existing course-search logic and return value unchanged.

Course matching must remain case-sensitive. For example, `Java` and `java` are treated as different course names.

 **3. application.properties - Configure Logging Levels** 

Complete the TODO sections in `src/main/resources/application.properties` to:

- Set the default (root) logging level to INFO.
- Enable DEBUG logging for the package com.startuplogging.

The configuration must allow `DEBUG`, `INFO`, and `WARN` messages from the application's package to appear in the console.

 **Expected Output** 

When the application starts, the console logs must contain the following messages in this order:

```
Loading initial course data
Initial course data loaded successfully

```

After loading the courses, the existing application allows users to search by entering course names.

For the inputs `Java`, `Python`, and `exit`, a representative console session is shown below.

```
Enter a course name to search.
Type exit to quit.
Course: Java
DEBUG... Searching for course Java
INFO ... Course Java found
Course is available.
Course: Python
DEBUG... Searching for course Python
WARN ... Course Python not found
Course is unavailable.
Course: exit
Course search closed.

```

In this example, `Java`, `Python`, and `exit` are entered by the user.

The `...` represents additional logging information that may appear between the log level and message.

Spring Boot startup messages, timestamps, thread names, and logger names may also appear in the console. Their exact formatting is not required.

Typing `exit` in any combination of uppercase and lowercase letters ends the search.

 **Important Instructions** 

- Modify only CourseDataLoader.java, CourseService.java, and application.properties.
- Complete the existing TODO sections and make the necessary changes to implement CommandLineRunner.
- Add the required imports where necessary.
- Use SLF4J for logging. Do not use System.out.println() to produce the required log messages.
- Use the existing CourseStore to store and search for courses.
- Do not modify existing constructors, fields, or method signatures, except for the changes required to implement CommandLineRunner.
- Do not change the existing course-search logic or its return value.
- Do not modify the console input handling or create a new input loop.
- Do not modify CourseStore.java, the main application class, pom.xml, or other project files.
- Ensure the startup messages and course-search logs use the specified logging levels and message text.

Note :  **Run the Spring Boot application before submitting and verify that the initial courses are loaded and the required log messages appear in the console.**

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-30T16:16:48.598Z  

```cpp
logging.level.root=INFO
logging.level.com.startuplogging=DEBUG
```

---

[View on CodeChef](https://www.codechef.com/problems/SPRBOOTLAB02)