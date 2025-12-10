package interview.iconnect.bookstore.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import interview.iconnect.bookstore.model.request.LoginRequest;
import interview.iconnect.bookstore.model.request.RegisterRequest;
import interview.iconnect.bookstore.model.response.JwtResponse;
import interview.iconnect.bookstore.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    // private final AuthService authService;

    // public AuthController(AuthService authService) {
    //     this.authService = authService;
    // }

    // // REGISTER
    // @PostMapping("/register")
    // public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
    //     authService.register(request.getEmail(), request.getPassword(), request.getRole());
    //     return ResponseEntity.ok("Registration success");
    // }

    // // LOGIN (return JWT)
    // @PostMapping("/login")
    // public ResponseEntity<?> login(@RequestBody LoginRequest request) {
    //     String token = authService.login(request.getEmail(), request.getPassword());
    //     return ResponseEntity.ok(new JwtResponse(token));
    // }

    private final AuthService authService;

     public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // =============================
    // REGISTER
    // =============================
    @PostMapping("/register")
    public ResponseEntity<JwtResponse> register(@RequestBody RegisterRequest request) {
        String token = authService.register(request.getEmail(), request.getPassword(), request.getRole());
        return ResponseEntity.ok(new JwtResponse(token));
    }

    // =============================
    // LOGIN
    // =============================
    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@RequestBody LoginRequest request) {
        String token = authService.login(request.getEmail(), request.getPassword());
        return ResponseEntity.ok(new JwtResponse(token));
    }
}



// ✔ Endpoint yang tersedia:
// POST → /api/auth/register

// Body:

// {
//   "email": "test@gmail.com",
//   "password": "123456",
//   "role": "USER"
// }

// POST → /api/auth/login

// Body:

// {
//   "email": "test@gmail.com",
//   "password": "123456"
// }


// Response:

// {
//   "token": "xxxxx.yyyyy.zzzzz"
// }



// fix

// 📤 Request & Response Example
// 1️⃣ Register

// POST /api/auth/register

// Body:

// {
//   "name": "naufal",
//   "email": "naufal@gmail.com",
//   "password": "123456"
// }


// Response:

// {
//   "token": "your.jwt.token"
// }

// 2️⃣ Login

// POST /api/auth/login

// Body:

// {
//   "email": "naufal@gmail.com",
//   "password": "123456"
// }


// Response:

// {
//   "token": "your.jwt.token"
// }