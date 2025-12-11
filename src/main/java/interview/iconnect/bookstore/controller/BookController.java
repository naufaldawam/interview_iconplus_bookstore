package interview.iconnect.bookstore.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.fasterxml.jackson.databind.ObjectMapper;

import interview.iconnect.bookstore.model.request.BookRequest;
import interview.iconnect.bookstore.model.response.ResponseMap;
import interview.iconnect.bookstore.service.BookService;
import interview.iconnect.bookstore.util.forLogging.GetTokenForLogging;
import interview.iconnect.bookstore.util.forLogging.LogInfoFormat;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

@RestController
@RequestMapping("/api/books")
@Slf4j
public class BookController {

    @Autowired
    private BookService bookService;

    @Autowired
    private LogInfoFormat logInfoFormat;

    @Autowired
    private GetTokenForLogging tokenUtil; 

    @PostMapping("/create")
    public ResponseEntity<ResponseMap> createBook(@RequestBody BookRequest request) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        
        ResponseMap response = bookService.createBook(request);

        String token = tokenUtil.getToken();

        if (response.getResponseCode().equals("00")) {
            String logmessageString = logInfoFormat.setLogInfo("Access create book",
                    objectMapper.writeValueAsString(request), 
                    objectMapper.writeValueAsString(response),
                    "/api/books/create", token, "");
            System.out.println(logmessageString);
            log.info(logmessageString);

            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/list")
    public ResponseEntity<ResponseMap> getAllBooks() throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        
        ResponseMap response = bookService.getAllBooks();

        String token = tokenUtil.getToken();

        if (response.getResponseCode().equals("00")) {
            String logmessageString = logInfoFormat.setLogInfo("Access list books",
                    "", 
                    objectMapper.writeValueAsString(response),
                    "/api/books/list", token, "");
            System.out.println(logmessageString);
            log.info(logmessageString);

            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/fetch")
    public ResponseEntity<ResponseMap> getBookById(@RequestBody Map<String, Long> request) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        
        Long id = request.get("id");
        ResponseMap response = bookService.getBookById(id);

        String token = tokenUtil.getToken();

        if (response.getResponseCode().equals("00")) {
            String logmessageString = logInfoFormat.setLogInfo("Access fetch book",
                    objectMapper.writeValueAsString(request),
                    objectMapper.writeValueAsString(response),
                    "/api/books/fetch", token, "");
            System.out.println(logmessageString);
            log.info(logmessageString);

            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    // ============================
    // UPDATE BOOK (POST)
    // ============================
    @PostMapping("/update/{id}")
    public ResponseEntity<ResponseMap> updateBook(@PathVariable Long id, @RequestBody BookRequest request) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        
        ResponseMap response = bookService.updateBook(id, request);

        String token = tokenUtil.getToken();

        if (response.getResponseCode().equals("00")) {
            String logmessageString = logInfoFormat.setLogInfo("Access update book",
                    objectMapper.writeValueAsString(request),
                    objectMapper.writeValueAsString(response),
                    "/api/books/update/" + id, token, "");
            System.out.println(logmessageString);
            log.info(logmessageString);

            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/delete/{id}")
    public ResponseEntity<ResponseMap> deleteBook(@PathVariable Long id) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        
        ResponseMap response = bookService.deleteBook(id);

        String token = tokenUtil.getToken();

        if (response.getResponseCode().equals("00")) {
            String logmessageString = logInfoFormat.setLogInfo("Access delete book",
                    "ID to delete: " + id,
                    objectMapper.writeValueAsString(response),
                    "/api/books/delete/" + id, token, "");
            System.out.println(logmessageString);
            log.info(logmessageString);

            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }
}