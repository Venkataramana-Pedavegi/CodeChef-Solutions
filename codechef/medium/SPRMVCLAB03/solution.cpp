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