package com.safearoute.controller;

import com.safearoute.entity.EmergencyContact;
import com.safearoute.entity.User;
import com.safearoute.repository.EmergencyContactRepository;
import com.safearoute.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmergencyContactRepository emergencyContactRepository;

    @GetMapping("/me/{userId}")
    public ResponseEntity<User> getProfile(@PathVariable Long userId) {
        Optional<User> user = userRepository.findById(userId);
        return user.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/emergency-contacts")
    public ResponseEntity<EmergencyContact> addEmergencyContact(@RequestBody EmergencyContact contact) {
        EmergencyContact saved = emergencyContactRepository.save(contact);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/emergency-contacts/{userId}")
    public ResponseEntity<List<EmergencyContact>> getContacts(@PathVariable Long userId) {
        List<EmergencyContact> contacts = emergencyContactRepository.findAll().stream()
                .filter(c -> c.getUser().getId().equals(userId)).toList();
        return ResponseEntity.ok(contacts);
    }
}
