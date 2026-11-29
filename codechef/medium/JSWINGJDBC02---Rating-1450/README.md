# JSWINGJDBC02 - Rating 1450

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Library Book Manager Using Java Swing and JDBC

A library requires a desktop application to manage its book inventory. Each book contains an  **ISBN, title, author, and number of available copies**.

The application must provide a Java Swing interface that allows librarians to add, search, update, and delete books. Book records must be stored persistently in a database using JDBC.

### Task

Complete only the following two files:

 **1. `BookRepository.java` — Database Operations** 

Implement the following methods using JDBC and `PreparedStatement`:

- save(Book book) — Insert a new book into the books table. ISBN values must be unique.
- findByIsbn(String isbn) — Retrieve the book matching the supplied ISBN. Return null if no matching book exists.
- updateCopies(String isbn, int copies) — Update the available copies of the matching book without modifying its other details.
- deleteByIsbn(String isbn) — Delete the book matching the supplied ISBN.
- count() — Return the total number of books stored in the database.

The `BookRepository` constructor and database table initialization are already provided. Do not modify them.

 **2. `BookManagerPanel.java` — Swing Interface** 

Implement the following methods:

- buildForm() — Create a Swing form containing ISBN, title, author, and copies fields; Add Book, Search, Update Copies, and Delete buttons; and a status label.
- addBook() — Validate all four fields, create a Book object, and save it using BookRepository. Reject duplicate ISBNs.
- searchBook() — Search using the ISBN field. If the book exists, populate the title, author, and copies fields with its stored values. Otherwise, display Book not found.
- updateBookCopies() — Validate the ISBN and copies fields, verify that the book exists, and update only its available copies in the database.
- deleteBook() — Validate the ISBN, verify that the book exists, and delete its record from the database.

The Swing components, button event listeners, and public getter methods are already declared. Preserve them.

### Validation Requirements
- Trim leading and trailing whitespace from ISBN, title, and author before validation.
- When adding a book, reject the submission if ISBN, title, or author is empty or contains only whitespace, or if copies is empty.
- Copies must be a valid non-negative integer (0 is allowed).
- Reject a duplicate ISBN without modifying the existing book.
- Searching requires only the ISBN field.
- Updating copies requires only the ISBN and copies fields; title and author need not be filled.
- Deleting requires only the ISBN field.
- Searching, updating, or deleting a nonexistent book must not insert a new record or modify unrelated records.
- Display an appropriate status message after each operation.
- Do not modify database records when validation fails.
### Expected Output

The application must display a Swing interface where librarians can perform the four operations and view their results through the status label.

Use the following status messages:

Condition	Status message
Missing required field	`All fields are required`
Copies is invalid or negative	`Invalid copies`
Duplicate ISBN	`Book already exists`
Successful addition	`Book added successfully`
Successful search	`Book found`
Book does not exist	`Book not found`
Successful update	`Copies updated successfully`
Successful deletion	`Book deleted successfully`
Other database error	`Operation failed`
### Sample Interactions

 **Sample 1 — Add a Book** 

Input:

```
ISBN: 9780134685991
Title: Effective Java
Author: Joshua Bloch
Copies: 5

```

Action: Click  **Add Book**.

Displayed message:

```
Book added successfully

```

The record is inserted into the database.

 **Sample 2 — Search for a Book** 

Input:

```
ISBN: 9780134685991

```

Action: Click  **Search**.

The stored title, author, and copies are displayed in the corresponding form fields.

Displayed message:

```
Book found

```

 **Sample 3 — Update Available Copies** 

Input:

```
ISBN: 9780134685991
Copies: 8

```

Action: Click  **Update Copies**.

Displayed message:

```
Copies updated successfully

```

The stored number of copies becomes `8`. The title and author remain unchanged.

 **Sample 4 — Search for an Unknown Book** 

Input:

```
ISBN: 9999999999999

```

Action: Click  **Search**.

Displayed message:

```
Book not found

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T13:54:56.119Z  

```cpp
            ps.executeUpdate();
        }
    }

    public int count() throws SQLException {

        String sql =
                "SELECT COUNT(*) FROM books";

        try (
                Connection con =
                        DriverManager.getConnection(url);

                PreparedStatement ps =
                        con.prepareStatement(sql);

                ResultSet rs =
                        ps.executeQuery()
        ) {

            rs.next();
            return rs.getInt(1);
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/JSWINGJDBC02)