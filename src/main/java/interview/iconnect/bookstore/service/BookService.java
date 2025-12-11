package interview.iconnect.bookstore.service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import interview.iconnect.bookstore.entity.Books;
import interview.iconnect.bookstore.model.request.BookRequest;
import interview.iconnect.bookstore.model.response.ResponseMap;
import interview.iconnect.bookstore.repository.BookRepository;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    // ============================
    // CREATE BOOK
    // ============================
    public ResponseMap createBook(BookRequest request) {
        ResponseMap response = new ResponseMap();

        try {
            Books book = new Books();
            book.setTitle(request.getTitle());
            book.setAuthor(request.getAuthor());
            book.setPrice(BigDecimal.valueOf(request.getPrice()));
            book.setStock(request.getStock());

            bookRepository.save(book);

            Map<String, Object> resultMap = new HashMap<>();
            resultMap.put("id", book.getId());
            resultMap.put("title", book.getTitle());
            resultMap.put("author", book.getAuthor());

            response.setStatus(true);
            response.setStatusCode("200");
            response.setResponseCode("00");
            response.setResponseMessage("Book created successfully");
            response.setResult(resultMap);

        } catch (Exception e) {
            response.setStatus(false);
            response.setStatusCode("500");
            response.setResponseCode("99");
            response.setResponseMessage("Error creating book: " + e.getMessage());
        }

        return response;
    }

    // ============================
    // GET ALL BOOKS
    // ============================
    public ResponseMap getAllBooks() {
        ResponseMap response = new ResponseMap();
        List<Books> listBooks = bookRepository.findAll();

        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("books", listBooks);

        response.setStatus(true);
        response.setStatusCode("200");
        response.setResponseCode("00");
        response.setResponseMessage("Success get all books");
        response.setResult(resultMap);

        return response;
    }

    // ============================
    // GET ONE BOOK (BY ID)
    // ============================
    public ResponseMap getBookById(Long id) {
        ResponseMap response = new ResponseMap();
        Optional<Books> bookOptional = bookRepository.findById(id);

        if (bookOptional.isPresent()) {
            response.setStatus(true);
            response.setStatusCode("200");
            response.setResponseCode("00");
            response.setResponseMessage("Success get book");

            Map<String, Object> resultMap = new HashMap<>();
            resultMap.put("book", bookOptional.get());
            response.setResult(resultMap);
        } else {
            response.setStatus(false);
            response.setStatusCode("200");
            response.setResponseCode("99");
            response.setResponseMessage("Book not found");
        }
        return response;
    }

    // ============================
    // UPDATE
    // ============================
    public ResponseMap updateBook(Long id, BookRequest request) {
        ResponseMap response = new ResponseMap();
        Optional<Books> bookOptional = bookRepository.findById(id);

        if (bookOptional.isPresent()) {
            Books book = bookOptional.get();

            // Update Field
            book.setTitle(request.getTitle());
            book.setAuthor(request.getAuthor());
            book.setPrice(BigDecimal.valueOf(request.getPrice()));
            book.setStock(request.getStock());

            bookRepository.save(book);

            Map<String, Object> resultMap = new HashMap<>();
            resultMap.put("id", book.getId());
            resultMap.put("title", book.getTitle());
            resultMap.put("author", book.getAuthor());

            response.setStatus(true);
            response.setStatusCode("200");
            response.setResponseCode("00");
            response.setResponseMessage("Book updated successfully");
            response.setResult(resultMap);
        } else {
            response.setStatus(false);
            response.setStatusCode("200");
            response.setResponseCode("99");
            response.setResponseMessage("Book ID not found for update");
        }
        return response;
    }

    // ============================
    // DELETE
    // ============================
    public ResponseMap deleteBook(Long id) {
        ResponseMap response = new ResponseMap();
        Optional<Books> bookOptional = bookRepository.findById(id);

        if (bookOptional.isPresent()) {
            bookRepository.delete(bookOptional.get());

            response.setStatus(true);
            response.setStatusCode("200");
            response.setResponseCode("00");
            response.setResponseMessage("Book deleted successfully");
            response.setResult(null);
        } else {
            response.setStatus(false);
            response.setStatusCode("200");
            response.setResponseCode("99");
            response.setResponseMessage("Book ID not found for delete");
        }
        return response;
    }
}