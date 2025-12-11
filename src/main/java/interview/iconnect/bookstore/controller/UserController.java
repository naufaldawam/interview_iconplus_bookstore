package interview.iconnect.bookstore.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.fasterxml.jackson.databind.ObjectMapper;

import interview.iconnect.bookstore.model.request.UpdateUserRequest;
import interview.iconnect.bookstore.model.response.ResponseMap;
import interview.iconnect.bookstore.service.UserService;
import interview.iconnect.bookstore.util.forLogging.GetTokenForLogging;
import interview.iconnect.bookstore.util.forLogging.LogInfoFormat;
import lombok.extern.slf4j.Slf4j;

import java.security.Principal;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@Slf4j
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private LogInfoFormat logInfoFormat;

    @Autowired
    private GetTokenForLogging tokenUtil;

    // CEK PROFILE SENDIRI
    @PostMapping("/me")
    public ResponseEntity<ResponseMap> getProfile(Principal principal) throws Exception {
        String myEmail = principal.getName();
        ObjectMapper objectMapper = new ObjectMapper();
        ResponseMap response = userService.getUserByEmail(myEmail);

        String token = tokenUtil.getToken();

        String requestLog = "{\"email\": \"" + myEmail + "\"}";

        if (response.getResponseCode().equals("00")) {
            String logmessageString = logInfoFormat.setLogInfo("Access get profile",
                    requestLog,
                    objectMapper.writeValueAsString(response),
                    "/api/users/me", token, "");

            System.out.println(logmessageString);
            log.info(logmessageString);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/fetch")
    public ResponseEntity<ResponseMap> getUserByEmail(@RequestBody Map<String, String> request) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        String targetEmail = request.get("email");
        ResponseMap response = userService.getUserByEmail(targetEmail);

        String token = tokenUtil.getToken();

        if (response.getResponseCode().equals("00")) {
            String logmessageString = logInfoFormat.setLogInfo("Access fetch user",
                    targetEmail,
                    objectMapper.writeValueAsString(response),
                    "/api/users/fetch", token, "");
            System.out.println(logmessageString);
            log.info(logmessageString);

            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/list")
    public ResponseEntity<ResponseMap> getAllUsers() throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        ResponseMap response = userService.getAllUsers();

        String token = tokenUtil.getToken();

        if (response.getResponseCode().equals("00")) {
            String logmessageString = logInfoFormat.setLogInfo("Access list users",
                    "",
                    objectMapper.writeValueAsString(response),
                    "/api/users/list", token, "");
            System.out.println(logmessageString);
            log.info(logmessageString);

            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/update/{id}")
    public ResponseEntity<ResponseMap> updateUser(@PathVariable Long id, @RequestBody UpdateUserRequest request)throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        ResponseMap response = userService.updateUser(id, request);

        String token = tokenUtil.getToken();

        if (response.getResponseCode().equals("00")) {
            String logmessageString = logInfoFormat.setLogInfo("Access update user",
                    objectMapper.writeValueAsString(request),
                    objectMapper.writeValueAsString(response),
                    "/api/users/update/" + id, token, "");
            System.out.println(logmessageString);
            log.info(logmessageString);

            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/delete/{id}")
    public ResponseEntity<ResponseMap> deleteUser(@PathVariable Long id) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        ResponseMap response = userService.deleteUser(id);

        String token = tokenUtil.getToken();

        if (response.getResponseCode().equals("00")) {
            String logmessageString = logInfoFormat.setLogInfo("Access delete user",
                    "ID to delete: " + id, 
                    objectMapper.writeValueAsString(response),
                    "/api/users/delete/" + id, token, "");
            System.out.println(logmessageString);
            log.info(logmessageString);

            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }
}