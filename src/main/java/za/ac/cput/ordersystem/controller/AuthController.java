package za.ac.cput.ordersystem.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.ordersystem.domain.LoginRequest;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final PasswordEncoder passwordEncoder;

    public AuthController(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(
            @RequestBody LoginRequest request) {

        if (request.username().equals("admin")
                && request.password().equals("password123")) {

            return ResponseEntity.ok("Login successful");
        }

        return ResponseEntity
                .status(401)
                .body("Invalid username or password");
    }
}