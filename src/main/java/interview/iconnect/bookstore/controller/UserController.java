package interview.iconnect.bookstore.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import interview.iconnect.bookstore.entity.Users;
import interview.iconnect.bookstore.model.request.UpdateUserRequest;
import interview.iconnect.bookstore.service.UserService;
import interview.iconnect.bookstore.util.JwtUtils;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final JwtUtils jwtUtils;

    public UserController(UserService userService, JwtUtils jwtUtils) {
        this.userService = userService;
        this.jwtUtils = jwtUtils;
    }

    // =======================
    // GET PROFILE (BY TOKEN)
    // =======================
    @GetMapping("/me")
    public ResponseEntity<?> getProfile(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        String email = jwtUtils.getEmailFromToken(token);
        Users user = userService.getUserByEmail(email);
        return ResponseEntity.ok(user);
    }

    // =======================
    // GET ALL USERS (ADMIN)
    // =======================
    @GetMapping
    public ResponseEntity<List<Users>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    // =======================
    // GET USER BY ID
    // =======================
    @GetMapping("/{id}")
    public ResponseEntity<Users> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    // =======================
    // UPDATE USER
    // =======================
    @PutMapping("/{id}")
    public ResponseEntity<Users> updateUser(@PathVariable Long id, @RequestBody UpdateUserRequest req) {

        Users update = new Users();
        update.setName(req.getName());
        update.setEmail(req.getEmail());
        update.setRole(req.getRole());

        return ResponseEntity.ok(userService.updateUser(id, update));
    }

    // =======================
    // DELETE USER
    // =======================
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok("User deleted");
    }

}

// ✔ GET /api/users/me

// Ambil profil user berdasarkan JWT token.

// Header:

// Authorization: Bearer <token>

// ✔ GET /api/users

// Ambil semua user → biasanya untuk admin.

// ✔ GET /api/users/{id}
// ✔ PUT /api/users/{id}

// Body:

// {
//   "fullname": "John Doe",
//   "email": "john@mail.com",
//   "role": "ADMIN"
// }

// ✔ DELETE /api/users/{id}
