package interview.iconnect.bookstore.service;

import java.util.List;

import org.springframework.stereotype.Service;

import interview.iconnect.bookstore.entity.Users;
import interview.iconnect.bookstore.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // GET ALL USERS (ADMIN)
    public List<Users> getAllUsers() {
        return userRepository.findAll();
    }

    // GET USER BY EMAIL (PROFILE)
    public Users getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // GET USER BY ID
    public Users getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // UPDATE USER
    public Users updateUser(Long id, Users updated) {
        Users user = getUserById(id);

        user.setName(updated.getName());
        user.setEmail(updated.getEmail());
        user.setRole(updated.getRole());

        return userRepository.save(user);
    }

    // DELETE
    public void deleteUser(Long id) {
        Users user = getUserById(id);
        userRepository.delete(user);
    }
}
