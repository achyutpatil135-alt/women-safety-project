package com.safearoute.controller;

import com.safearoute.entity.User;
import com.safearoute.entity.VolunteerProfile;
import com.safearoute.repository.UserRepository;
import com.safearoute.repository.VolunteerProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private VolunteerProfileRepository volunteerProfileRepository;

    @GetMapping("/users")
    public ResponseEntity<List<User>> listUsers() {
        return ResponseEntity.ok(userRepository.findAll());
    }

    @GetMapping("/volunteers/pending")
    public ResponseEntity<List<VolunteerProfile>> pendingVolunteers() {
        List<VolunteerProfile> pending = volunteerProfileRepository.findAll().stream()
                .filter(vp -> vp.getVerificationStatus() != null && vp.getVerificationStatus().equalsIgnoreCase("PENDING"))
                .toList();
        return ResponseEntity.ok(pending);
    }

    @PutMapping("/volunteers/{volunteerId}/verify")
    public ResponseEntity<VolunteerProfile> verifyVolunteer(@PathVariable Long volunteerId,
                                                            @RequestParam Long adminId) {
        VolunteerProfile vp = volunteerProfileRepository.findById(volunteerId)
                .orElseThrow(() -> new RuntimeException("Volunteer profile not found"));
        vp.setVerificationStatus("VERIFIED");
        vp.setVerifiedBy(adminId);
        vp.setVerifiedAt(java.time.LocalDateTime.now());
        return ResponseEntity.ok(volunteerProfileRepository.save(vp));
    }
}
