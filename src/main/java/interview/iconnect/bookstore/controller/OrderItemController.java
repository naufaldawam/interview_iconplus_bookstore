package interview.iconnect.bookstore.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import interview.iconnect.bookstore.model.response.ResponseMap;
import interview.iconnect.bookstore.service.OrderItemService;
import interview.iconnect.bookstore.util.forLogging.GetTokenForLogging;
import interview.iconnect.bookstore.util.forLogging.LogInfoFormat;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

@RestController
@RequestMapping("/api/order-items")
@Slf4j
public class OrderItemController {

    @Autowired
    private OrderItemService orderItemService;
    @Autowired
    private LogInfoFormat logInfoFormat;
    @Autowired
    private GetTokenForLogging tokenUtil;

    // LIST (POST)
    @PostMapping("/list")
    public ResponseEntity<ResponseMap> list() throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        ResponseMap response = orderItemService.getAll();
        String token = tokenUtil.getToken();

        if (response.getResponseCode().equals("00")) {
            String logmessageString = logInfoFormat.setLogInfo("Access list order items",
                    "", objectMapper.writeValueAsString(response),
                    "/api/order-items/list", token, "");
            System.out.println(logmessageString);
            log.info(logmessageString);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // FETCH (POST)
    @PostMapping("/fetch")
    public ResponseEntity<ResponseMap> fetch(@RequestBody Map<String, Long> req) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        Long id = req.get("id");
        ResponseMap response = orderItemService.getById(id);
        String token = tokenUtil.getToken();

        if (response.getResponseCode().equals("00")) {
            String logmessageString = logInfoFormat.setLogInfo("Access fetch order item",
                    objectMapper.writeValueAsString(req),
                    objectMapper.writeValueAsString(response),
                    "/api/order-items/fetch", token, "");
            System.out.println(logmessageString);
            log.info(logmessageString);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }
}