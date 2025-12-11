package interview.iconnect.bookstore.service;

import interview.iconnect.bookstore.entity.Users;
import interview.iconnect.bookstore.model.request.LoginRequest;
import interview.iconnect.bookstore.model.request.RegisterRequest;
import interview.iconnect.bookstore.model.response.ResponseMap;
import interview.iconnect.bookstore.repository.UserRepository;
import interview.iconnect.bookstore.util.JwtUtils;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtils jwtUtils;

    public ResponseMap register(RegisterRequest request) {
        ResponseMap response = new ResponseMap();

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            response.setStatus(false);
            response.setStatusCode("200");
            response.setResponseCode("99");
            response.setResponseMessage("Email already exists!");
        } else {
            Users user = new Users();
            user.setName(request.getName());
            user.setEmail(request.getEmail());
            user.setPassword(passwordEncoder.encode(request.getPassword()));
            user.setRole(request.getRole());

            userRepository.save(user);

            Map<String, Object> resultMap = new HashMap<>();
            resultMap.put("name", user.getName());
            resultMap.put("email", user.getEmail());
            resultMap.put("name", user.getName());
            resultMap.put("role", user.getRole());

            response.setStatus(true);
            response.setStatusCode("200");
            response.setResponseCode("00");
            response.setResponseMessage("User registered successfully");
            response.setResult(resultMap);
        }
        return response;
    }

    public ResponseMap login(LoginRequest request) {
        ResponseMap response = new ResponseMap();

        Optional<Users> userOptional = userRepository.findByEmail(request.getEmail());

        if (userOptional.isEmpty() || !passwordEncoder.matches(request.getPassword(), userOptional.get().getPassword())) {
            response.setStatus(false);
            response.setStatusCode("200"); 
            response.setResponseCode("99");
            response.setResponseMessage("Email or Password incorrect!");
        } else {
            Users user = userOptional.get();

            String token = jwtUtils.generateToken(user.getEmail(), user.getRole());

            Map<String, Object> resultMap = new HashMap<>();
            resultMap.put("email", user.getEmail());
            resultMap.put("name", user.getName());
            resultMap.put("role", user.getRole());
            resultMap.put("token", token); 

            response.setStatus(true);
            response.setStatusCode("200");
            response.setResponseCode("00");
            response.setResponseMessage("Login successful");
            response.setResult(resultMap);
        }

        return response;
    }

}
