package com.safearoute.controller;

import com.safearoute.entity.Incident;
import com.safearoute.entity.User;
import com.safearoute.enums.IncidentStatus;
import com.safearoute.repository.IncidentRepository;
import com.safearoute.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incidents")
public class IncidentController {

    @Autowired
    private IncidentRepository incidentRepository;
    @Autowired
    private UserRepository userRepository;

    @PostMapping("/sos")
    public ResponseEntity<Incident> createIncident(@RequestParam Long userId,
                                                   @RequestParam Double latitude,
                                                   @RequestParam Double longitude,
                                                   @RequestParam(required = false) String description) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        Incident incident = new Incident();
        incident.setUser(user);
        incident.setInitialLatitude(latitude);
        incident.setInitialLongitude(longitude);
        incident.setCurrentLatitude(latitude);
        incident.setCurrentLongitude(longitude);
        incident.setDescription(description);
        incident.setStatus(IncidentStatus.ALERT_SENT);
        Incident saved = incidentRepository.save(incident);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Incident> getIncident(@PathVariable Long id) {
        return incidentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/history/{userId}")
    public ResponseEntity<List<Incident>> getHistory(@PathVariable Long userId) {
        List<Incident> history = incidentRepository.findAll().stream()
                .filter(i -> i.getUser().getId().equals(userId)).toList();
        return ResponseEntity.ok(history);
    }
}
