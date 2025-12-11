package interview.iconnect.bookstore.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.fasterxml.jackson.databind.ObjectMapper;

import interview.iconnect.bookstore.model.request.LoginRequest;
import interview.iconnect.bookstore.model.request.RegisterRequest;
import interview.iconnect.bookstore.model.response.ResponseMap;
import interview.iconnect.bookstore.service.AuthService;
import interview.iconnect.bookstore.util.forLogging.LogInfoFormat;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/auth")
@Slf4j
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private LogInfoFormat logInfoFormat;

    @PostMapping("/register")
    public ResponseEntity<ResponseMap> register(@RequestBody RegisterRequest request) throws Exception {
        ResponseMap response = authService.register(request);
        ObjectMapper objectMapper = new ObjectMapper();

        if (response.getResponseCode().equals("00")) {
            String logmessageString = logInfoFormat.setLogInfo("Access register users",
                    objectMapper.writeValueAsString(request),
                    objectMapper.writeValueAsString(response), "/api/auth/register", "", "");

            System.out.println(logmessageString);
            log.info(logmessageString);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);

        }
    }

    @PostMapping("/login")
    public ResponseEntity<ResponseMap> register(@RequestBody LoginRequest request) throws Exception {
        ResponseMap response = authService.login(request);
        ObjectMapper objectMapper = new ObjectMapper();

        if (response.getResponseCode().equals("00")) {
            String logmessageString = logInfoFormat.setLogInfo("Access user login",
                    objectMapper.writeValueAsString(request),
                    objectMapper.writeValueAsString(response), "/api/auth/login", "", "");

            System.out.println(logmessageString);
            log.info(logmessageString);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);

        }
    }
}
