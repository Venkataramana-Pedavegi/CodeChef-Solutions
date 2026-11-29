# SPRMVCLAB02

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Lab - Course Registration Using Spring MVC

Build the controller layer of a simple  **Course Registration**  application using Spring MVC.

The course data and business logic are already provided. Your task is to complete the Spring MVC controller so that incoming requests are mapped to the correct controller methods, data is added to the `Model`, and the correct logical view name is returned.

Your task is to  **complete and update `CourseController.java` to create a REST controller**  that handles course listing and registration requests.

You must modify only:

`SpringMVCLab/src/main/java/com/springmvc/controller/CourseController.java`

 **Requirements** 

 **1. Configure the REST Controller** 

- Register CourseController as a Spring REST controller.
- Set /api/courses as the base URL for all methods in this controller.
- The controller must return data directly in HTTP responses instead of returning view names.

 **2. Complete Constructor Injection** 

The constructor receives a `CourseService` object.

- Replace the existing null assignment with the provided CourseService object.
- Store it in the existing courseService field.
- Do not create a new CourseService object inside the controller.

 **3. Implement GET /api/courses** 

The provided template contains a method named `showCourses()`.

Update this method to:

- Rename it to getCourses().
- Configure it to handle HTTP GET requests at /api/courses.
- Remove the Model parameter because this is a REST API.
- Call courseService.getCourses().
- Return the result directly to the client, using a return type compatible with the service method.
- Do not return a view name or add data to a model.

 **4. Implement POST /api/courses/register** 

The provided template contains a method named `registerCourse()`.

Complete this method to:

- Configure it to handle HTTP POST requests at /api/courses/register.
- Accept two request parameters named student and course.
- Use @RequestParam to read both parameters as strings.
- Remove the Model parameter.
- Call courseService.registerCourse(student, course).
- Return the result of this service method directly to the client.
- Do not return a view name or add data to a model.

 **Note:**  Do not modify `Course.java`, `CourseService.java`, or `pom.xml`.

### Spring MVC Request Flow

This lab demonstrates the standard Spring MVC request flow:

```
Request → DispatcherServlet → Controller → Service → Model → View

```

The automated tests verify the controller mappings, model data, returned views, and controller behavior.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T15:12:27.261Z  

```cpp

    private final CourseService courseService;

    public CourseController(
            CourseService courseService) {

        this.courseService = courseService;
    }

    @GetMapping
    public List<Course> getCourses() {
        return courseService.getCourses();
    }

    @PostMapping("/register")
    public String registerCourse(
            @RequestParam("student") String student,
            @RequestParam("course") String course) {

        return courseService.registerCourse(
            student,
            course
        );
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/SPRMVCLAB02)