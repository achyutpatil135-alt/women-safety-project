package com.safearoute.controller;

import com.safearoute.entity.Incident;
import com.safearoute.entity.IncidentResponse;
import com.safearoute.entity.User;
import com.safearoute.enums.ResponseStatus;
import com.safearoute.repository.IncidentRepository;
import com.safearoute.repository.IncidentResponseRepository;
import com.safearoute.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/volunteers")
public class VolunteerController {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private IncidentRepository incidentRepository;
    @Autowired
    private IncidentResponseRepository incidentResponseRepository;

    @PostMapping("/incidents/{incidentId}/accept")
    public ResponseEntity<IncidentResponse> acceptIncident(@PathVariable Long incidentId,
                                                           @RequestParam Long volunteerId) {
        Incident incident = incidentRepository.findById(incidentId).orElseThrow(() -> new RuntimeException("Incident not found"));
        User volunteer = userRepository.findById(volunteerId).orElseThrow(() -> new RuntimeException("Volunteer not found"));
        IncidentResponse response = new IncidentResponse();
        response.setIncident(incident);
        response.setVolunteer(volunteer);
        response.setResponseStatus(ResponseStatus.ACCEPTED);
        response.setAcceptedAt(java.time.LocalDateTime.now());
        IncidentResponse saved = incidentResponseRepository.save(response);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/incidents/{incidentId}/decline")
    public ResponseEntity<IncidentResponse> declineIncident(@PathVariable Long incidentId,
                                                            @RequestParam Long volunteerId) {
        Incident incident = incidentRepository.findById(incidentId).orElseThrow(() -> new RuntimeException("Incident not found"));
        User volunteer = userRepository.findById(volunteerId).orElseThrow(() -> new RuntimeException("Volunteer not found"));
        IncidentResponse response = new IncidentResponse();
        response.setIncident(incident);
        response.setVolunteer(volunteer);
        response.setResponseStatus(ResponseStatus.DECLINED);
        response.setDeclinedAt(java.time.LocalDateTime.now());
        IncidentResponse saved = incidentResponseRepository.save(response);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/incidents/{volunteerId}")
    public ResponseEntity<List<IncidentResponse>> getResponses(@PathVariable Long volunteerId) {
        List<IncidentResponse> responses = incidentResponseRepository.findAll().stream()
                .filter(r -> r.getVolunteer().getId().equals(volunteerId)).toList();
        return ResponseEntity.ok(responses);
    }
}
