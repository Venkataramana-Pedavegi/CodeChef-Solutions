# SPRMVCLAB03

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Lab - Library Book Explorer Using Spring MVC

A library management application allows students to explore available books and borrow them through a web interface.

The application uses  **Spring MVC**  to handle HTTP requests and communicate with the service layer.

The project already includes:

- Book Model: Represents book information.
- Book Service: Provides operations for retrieving and borrowing books.
- Spring Boot Launcher: Starts the backend application on port 8080.
- Frontend: Provides the user interface on port 3000.
- Frontend Proxy: Forwards API requests from the frontend to the backend.

Your task is to complete the controller layer by configuring the provided `BookController` class using appropriate Spring MVC annotations.

 **What You Need to Implement** 

Modify only the following file:

`SpringMVCLab2/src/main/java/com/springmvc/controller/BookController.java`

 **1. REST Controller Configuration** 

- Configure BookController as a Spring REST controller.
- Set /api/books as the base request path for all endpoints in the controller.

 **2. Constructor Dependency Injection** 

- Initialize the provided BookService dependency through the constructor.
- Store the dependency in the existing service field.

 **3. Retrieve All Books — `getBooks()`** 

- Configure getBooks() to handle GET /api/books.
- Return all books retrieved from BookService.

 **4. Retrieve a Book by ID — `getBook(int id)`** 

- Configure getBook(int id) to handle GET /api/books/{id}.
- Extract the book ID from the URL using @PathVariable.
- Return the corresponding book using BookService.

 **5. Borrow a Book — `borrowBook(String student, int id)`** 

- Configure borrowBook(String student, int id) to handle POST /api/books/borrow.
- Extract student and id from the request query parameters using @RequestParam.
- Return the result of BookService.borrowBook(student, id).

 **API Endpoints** 

HTTP Method	Endpoint	Description
GET	`/api/books`	Retrieve all books
GET	`/api/books/{id}`	Retrieve a book by ID
POST	`/api/books/borrow?student=Aman&id=1`	Borrow a book for a student

 **Application Request Flow** 

The completed application follows this request-processing flow:

`Browser → Frontend → DispatcherServlet → Controller → Service → Model → HTTP Response → Frontend`

 **Important Notes** 

- Modify only BookController.java.
- Preserve the existing class names, method names, method signatures, and package structure.
- Do not modify the model, service layer, frontend, Spring Boot launcher, Maven configuration, or application.properties.
- Use Spring MVC annotations to configure the required endpoints and request parameters.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T15:19:27.077Z  

```cpp
    }

    @GetMapping
    public List<Book> getBooks() {
        return bookService.getBooks();
    }

    @GetMapping("/{id}")
    public Book getBook(
            @PathVariable("id") int id) {

        return bookService.getBook(id);
    }

    @PostMapping("/borrow")
    public String borrowBook(
            @RequestParam("student") String student,
            @RequestParam("id") int id) {

        return bookService.borrowBook(
            student,
            id
        );
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/SPRMVCLAB03)