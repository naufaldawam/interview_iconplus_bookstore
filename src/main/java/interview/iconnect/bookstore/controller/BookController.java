package interview.iconnect.bookstore.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import interview.iconnect.bookstore.entity.Books;
import interview.iconnect.bookstore.model.request.BookRequest;
import interview.iconnect.bookstore.service.BookService;
import interview.iconnect.bookstore.util.LogInfoFormat;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private BookService bookService;
    private LogInfoFormat logInfoFormat;


    @GetMapping
    public ResponseEntity<List<Books>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    // ============================
    // GET BOOK BY ID
    // ============================
    @GetMapping("/{id}")
    public ResponseEntity<Books> getBookById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBookById(id));
    }

    // ============================
    // CREATE BOOK
    // ============================
    @PostMapping
    public ResponseEntity<Books> createBook(@RequestBody BookRequest req) {
        Books book = new Books();
        book.setTitle(req.getTitle());
        book.setAuthor(req.getAuthor());
        book.setPrice(BigDecimal.valueOf(req.getPrice()));
        book.setStock(req.getStock());

        return ResponseEntity.ok(bookService.createBook(book));
    }

    // ============================
    // UPDATE BOOK
    // ============================
    @PutMapping("/{id}")
    public ResponseEntity<Books> updateBook(@PathVariable Long id, @RequestBody BookRequest req) {

        Books book = new Books();
        book.setTitle(req.getTitle());
        book.setAuthor(req.getAuthor());
        book.setPrice(BigDecimal.valueOf(req.getPrice()));
        book.setStock(req.getStock());

        return ResponseEntity.ok(bookService.updateBook(id, book));
    }

    // ============================
    // DELETE BOOK
    // ============================
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.ok("Book deleted successfully");
    }
}

// Create Book

// POST /api/books

// Body:

// {
//   "title": "Atomic Habits",
//   "author": "James Clear",
//   "price": 125000,
//   "stock": 10
// }

