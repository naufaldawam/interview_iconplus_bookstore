package interview.iconnect.bookstore.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import interview.iconnect.bookstore.entity.Category;
import interview.iconnect.bookstore.model.response.ResponseMap;
import interview.iconnect.bookstore.service.CategoryService;
import interview.iconnect.bookstore.util.forLogging.GetTokenForLogging;
import interview.iconnect.bookstore.util.forLogging.LogInfoFormat;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

@RestController
@RequestMapping("/api/categories")
@Slf4j
public class CategoryController {

    @Autowired
    private CategoryService categoryService;
    @Autowired
    private LogInfoFormat logInfoFormat;
    @Autowired
    private GetTokenForLogging tokenUtil;

    @PostMapping("/create")
    public ResponseEntity<ResponseMap> create(@RequestBody Category req) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        ResponseMap response = categoryService.create(req);
        String token = tokenUtil.getToken();

        if (response.getResponseCode().equals("00")) {
            String logmessageString = logInfoFormat.setLogInfo("Access create category",
                    objectMapper.writeValueAsString(req),
                    objectMapper.writeValueAsString(response),
                    "/api/categories/create", token, "");
            System.out.println(logmessageString);
            log.info(logmessageString);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @PostMapping("/list")
    public ResponseEntity<ResponseMap> list() throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        ResponseMap response = categoryService.getAll();
        String token = tokenUtil.getToken();

        if (response.getResponseCode().equals("00")) {
            String logmessageString = logInfoFormat.setLogInfo("Access list categories",
                    "", objectMapper.writeValueAsString(response),
                    "/api/categories/list", token, "");
            System.out.println(logmessageString);
            log.info(logmessageString);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @PostMapping("/fetch")
    public ResponseEntity<ResponseMap> fetch(@RequestBody Map<String, Long> req) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        Long id = req.get("id");
        ResponseMap response = categoryService.getById(id);
        String token = tokenUtil.getToken();

        if (response.getResponseCode().equals("00")) {
            String logmessageString = logInfoFormat.setLogInfo("Access fetch category",
                    objectMapper.writeValueAsString(req),
                    objectMapper.writeValueAsString(response),
                    "/api/categories/fetch", token, "");
            System.out.println(logmessageString);
            log.info(logmessageString);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @PostMapping("/update/{id}")
    public ResponseEntity<ResponseMap> update(@PathVariable Long id, @RequestBody Category req) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        ResponseMap response = categoryService.update(id, req);
        String token = tokenUtil.getToken();

        if (response.getResponseCode().equals("00")) {
            String logmessageString = logInfoFormat.setLogInfo("Access update category",
                    objectMapper.writeValueAsString(req),
                    objectMapper.writeValueAsString(response),
                    "/api/categories/update/" + id, token, "");
            System.out.println(logmessageString);
            log.info(logmessageString);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @PostMapping("/delete/{id}")
    public ResponseEntity<ResponseMap> delete(@PathVariable Long id) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        ResponseMap response = categoryService.delete(id);
        String token = tokenUtil.getToken();

        if (response.getResponseCode().equals("00")) {
            String logmessageString = logInfoFormat.setLogInfo("Access delete category",
                    "ID: " + id,
                    objectMapper.writeValueAsString(response),
                    "/api/categories/delete/" + id, token, "");
            System.out.println(logmessageString);
            log.info(logmessageString);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
}