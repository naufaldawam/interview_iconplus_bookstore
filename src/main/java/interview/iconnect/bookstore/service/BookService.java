package interview.iconnect.bookstore.service;

import java.util.List;

import org.springframework.stereotype.Service;

import interview.iconnect.bookstore.entity.Books;
import interview.iconnect.bookstore.repository.BookRepository;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // CREATE BOOK
    public Books createBook(Books book) {
        return bookRepository.save(book);
    }

    // GET ALL BOOKS
    public List<Books> getAllBooks() {
        return bookRepository.findAll();
    }

    // GET ONE BOOK
    public Books getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
    }

    // UPDATE
    public Books updateBook(Long id, Books updated) {
        Books existing = getBookById(id);

        existing.setTitle(updated.getTitle());
        existing.setAuthor(updated.getAuthor());
        existing.setPrice(updated.getPrice());
        existing.setStock(updated.getStock());

        return bookRepository.save(existing);
    }

    // DELETE
    public void deleteBook(Long id) {
        Books book = getBookById(id);
        bookRepository.delete(book);
    }
}
