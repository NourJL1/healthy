package api.controllers;

import api.dto.HealthRequestDTO;
import api.dto.HealthResponseDTO;
import api.services.HealthService;
import api.model.User;
import api.repositories.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/health")
@CrossOrigin("*")
public class HealthController {

    @Autowired
    private HealthService healthService;

    @Autowired
    private UserRepository userRepository; // ✅ Make sure this is here

    @PostMapping("/createUser")
public ResponseEntity<User> createUser(@RequestBody User user) {
    return ResponseEntity.ok(userRepository.save(user));
}


    @PostMapping("/calculateGoals")
    public HealthResponseDTO calculateGoals(@RequestBody HealthRequestDTO request) {
        return healthService.calculateGoals(request);
    }
}
