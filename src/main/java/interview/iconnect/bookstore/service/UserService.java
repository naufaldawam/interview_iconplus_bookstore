package interview.iconnect.bookstore.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder; // -> Kalau mau update password alias blm ada kebutuhan
import org.springframework.stereotype.Service;

import interview.iconnect.bookstore.entity.Users;
import interview.iconnect.bookstore.model.request.UpdateUserRequest;
import interview.iconnect.bookstore.model.response.ResponseMap;
import interview.iconnect.bookstore.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // =======================
    // GET PROFILE (BY EMAIL)
    // =======================
    public ResponseMap getUserByEmail(String email) {

        ResponseMap response = new ResponseMap();
        Optional<Users> userOptional = userRepository.findByEmail(email);

        if (userOptional.isPresent()) {
            Users user = userOptional.get();
            Map<String, Object> resultMap = new HashMap<>();
            resultMap.put("id", user.getId());
            resultMap.put("name", user.getName());
            resultMap.put("email", user.getEmail());
            resultMap.put("role", user.getRole());

            response.setStatus(true);
            response.setStatusCode("200");
            response.setResponseCode("00");
            response.setResponseMessage("Success get profile");
            response.setResult(resultMap);
        } else {
            response.setStatus(false);
            response.setStatusCode("200");
            response.setResponseCode("99");
            response.setResponseMessage("User not found");
        }
        return response;
    }

    // =======================
    // GET ALL USERS
    // =======================
    public ResponseMap getAllUsers() {
        ResponseMap response = new ResponseMap();
        List<Users> listUsers = userRepository.findAll();

        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("users", listUsers);

        response.setStatus(true);
        response.setStatusCode("200");
        response.setResponseCode("00");
        response.setResponseMessage("Success get all users");
        response.setResult(resultMap);

        return response;
    }

    // =======================
    // GET BY ID
    // =======================
    public ResponseMap getUserById(Long id) {
        ResponseMap response = new ResponseMap();
        Optional<Users> userOptional = userRepository.findById(id);

        if (userOptional.isPresent()) {
            response.setStatus(true);
            response.setStatusCode("200");
            response.setResponseCode("00");
            response.setResponseMessage("Success get user");
            
            Map<String, Object> resultMap = new HashMap<>();
            resultMap.put("user", userOptional.get());
            response.setResult(resultMap);
        } else {
            response.setStatus(false);
            response.setStatusCode("200");
            response.setResponseCode("99");
            response.setResponseMessage("User ID not found");
        }
        return response;
    }

    // =======================
    // UPDATE USER
    // =======================
    public ResponseMap updateUser(Long id, UpdateUserRequest request) {
        ResponseMap response = new ResponseMap();
        Optional<Users> userOptional = userRepository.findById(id);

        if (userOptional.isPresent()) {
            Users user = userOptional.get();
            
            user.setName(request.getName());
            user.setEmail(request.getEmail());
            user.setRole(request.getRole());
            
            userRepository.save(user);

            Map<String, Object> resultMap = new HashMap<>();
            resultMap.put("id", user.getId());
            resultMap.put("name", user.getName());
            resultMap.put("email", user.getEmail());
            resultMap.put("role", user.getRole());

            response.setStatus(true);
            response.setStatusCode("200");
            response.setResponseCode("00");
            response.setResponseMessage("User updated successfully");
            response.setResult(resultMap);
        } else {
            response.setStatus(false);
            response.setStatusCode("200");
            response.setResponseCode("99");
            response.setResponseMessage("User not found for update");
        }
        return response;
    }

    // =======================
    // DELETE USER
    // =======================
    public ResponseMap deleteUser(Long id) {
        ResponseMap response = new ResponseMap();
        Optional<Users> userOptional = userRepository.findById(id);

        if (userOptional.isPresent()) {
            userRepository.delete(userOptional.get());

            response.setStatus(true);
            response.setStatusCode("200");
            response.setResponseCode("00");
            response.setResponseMessage("User deleted successfully");
            response.setResult(null); 
        } else {
            response.setStatus(false);
            response.setStatusCode("200");
            response.setResponseCode("99");
            response.setResponseMessage("User not found for delete");
        }
        return response;
    }
}