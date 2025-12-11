package interview.iconnect.bookstore.controller;

import java.security.Principal;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.fasterxml.jackson.databind.ObjectMapper;

import interview.iconnect.bookstore.model.request.OrderRequest;
import interview.iconnect.bookstore.model.response.ResponseMap;
import interview.iconnect.bookstore.service.OrderService;
import interview.iconnect.bookstore.util.forLogging.GetTokenForLogging;
import interview.iconnect.bookstore.util.forLogging.LogInfoFormat;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/orders")
@Slf4j
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private LogInfoFormat logInfoFormat;

    @Autowired
    private GetTokenForLogging tokenUtil;

    @PostMapping("/create")
    public ResponseEntity<ResponseMap> createOrder(
            @RequestBody OrderRequest request,
            Principal principal
    ) throws Exception {
        
        ObjectMapper objectMapper = new ObjectMapper();
        String userEmail = principal.getName();
        
        ResponseMap response = orderService.createOrder(userEmail, request);
        String token = tokenUtil.getToken();

        if (response.getResponseCode().equals("00")) {
            String logmessageString = logInfoFormat.setLogInfo("Access create order",
                    objectMapper.writeValueAsString(request),
                    objectMapper.writeValueAsString(response),
                    "/api/orders/create", token, "");
            System.out.println(logmessageString);
            log.info(logmessageString);

            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }


    @PostMapping("/list")
    public ResponseEntity<ResponseMap> getOrdersForUser(Principal principal) throws Exception {
        
        ObjectMapper objectMapper = new ObjectMapper();
        String userEmail = principal.getName();
        
        ResponseMap response = orderService.getOrdersForUser(userEmail);
        String token = tokenUtil.getToken();

        if (response.getResponseCode().equals("00")) {
            String logmessageString = logInfoFormat.setLogInfo("Access list my orders",
                    "User: " + userEmail,
                    objectMapper.writeValueAsString(response),
                    "/api/orders/list", token, "");
            System.out.println(logmessageString);
            log.info(logmessageString);

            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @PostMapping("/fetch")
    public ResponseEntity<ResponseMap> getOrderById(@RequestBody Map<String, Long> request) throws Exception {
        
        ObjectMapper objectMapper = new ObjectMapper();
        Long orderId = request.get("orderId");
        
        ResponseMap response = orderService.getOrderById(orderId);
        String token = tokenUtil.getToken();

        if (response.getResponseCode().equals("00")) {
            String logmessageString = logInfoFormat.setLogInfo("Access fetch order detail",
                    objectMapper.writeValueAsString(request),
                    objectMapper.writeValueAsString(response),
                    "/api/orders/fetch", token, "");
            System.out.println(logmessageString);
            log.info(logmessageString);

            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }


    @PostMapping("/pay/{orderId}")
    public ResponseEntity<ResponseMap> payOrder(
            @PathVariable Long orderId,
            Principal principal
    ) throws Exception {
        
        ObjectMapper objectMapper = new ObjectMapper();
        String userEmail = principal.getName();
        
        ResponseMap response = orderService.payOrder(orderId, userEmail);
        String token = tokenUtil.getToken();

        if (response.getResponseCode().equals("00")) {
            String logmessageString = logInfoFormat.setLogInfo("Access pay order",
                    "OrderID: " + orderId,
                    objectMapper.writeValueAsString(response),
                    "/api/orders/pay/" + orderId, token, "");
            System.out.println(logmessageString);
            log.info(logmessageString);

            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }
}

