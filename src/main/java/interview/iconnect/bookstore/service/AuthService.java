package interview.iconnect.bookstore.service;

import interview.iconnect.bookstore.entity.Users;
import interview.iconnect.bookstore.repository.UserRepository;
import interview.iconnect.bookstore.util.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    // REGISTER
    public String register(String email, String password, String role) {
        if (userRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Email already exists!");
        }

        Users user = new Users();
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(role);

        userRepository.save(user);

        return "User registered successfully";
    }

    // LOGIN -> OUTPUT JWT TOKEN
    public String login(String email, String password) {
        // Authenticates using Spring Security
        // authenticationManager.authenticate(
        //         new UsernamePasswordAuthenticationToken(email, password)
        // );

        Users user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Generate JWT
        return jwtUtils.generateToken(user.getEmail(), user.getRole());
    }

    // DIPAKAI OLEH SPRING SECURITY
    @Override
    public UserDetails loadUserByUsername(String email) {

        Users user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getEmail())
                .password(user.getPassword())
                .roles(user.getRole())
                .build();
    }
}
