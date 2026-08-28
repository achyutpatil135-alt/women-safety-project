package com.safearoute.controller;

import com.safearoute.entity.User;
import com.safearoute.enums.Role;
import com.safearoute.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user) {
        // In real application, add password hashing and validation
        user.setRole(Role.WOMAN_USER);
        User saved = userRepository.save(user);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User user) {
        Optional<User> found = userRepository.findAll().stream()
                .filter(u -> u.getEmail().equals(user.getEmail()) && u.getPassword().equals(user.getPassword()))
                .findFirst();
        if (found.isPresent()) {
            // Return dummy token for demonstration
            return ResponseEntity.ok("dummy-jwt-token");
        }
        return ResponseEntity.status(401).body("Invalid credentials");
    }
}
