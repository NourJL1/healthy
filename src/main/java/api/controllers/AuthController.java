package api.controllers;

import api.dto.AuthRequestDTO;
import api.dto.AuthResponseDTO;
import api.dto.RegisterDTO;
import api.model.User;
import api.repositories.UserRepository;
import api.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    // REGISTER
    @PostMapping("/register")
public ResponseEntity<AuthResponseDTO> register(@RequestBody RegisterDTO dto) {
    if (userRepository.findByEmail(dto.getEmail()) != null) {
        return ResponseEntity.badRequest().build();
    }

    User user = new User();
    user.setName(dto.getName());
    user.setEmail(dto.getEmail());
    user.setPassword(passwordEncoder.encode(dto.getPassword()));
    user.setAge(dto.getAge());
    user.setGender(dto.getGender());
    user.setHeight(dto.getHeight());
    user.setWeight(dto.getWeight());
    user.setActivityLevel(dto.getActivityLevel());
    user.setGoal(dto.getGoal());

    userRepository.save(user);

    String token = jwtUtil.generateToken(user.getEmail());

    return ResponseEntity.ok(new AuthResponseDTO(token));
}


    // LOGIN
    @PostMapping("/login")
public ResponseEntity<AuthResponseDTO> login(@RequestBody AuthRequestDTO request) {
    try {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        String token = jwtUtil.generateToken(request.getEmail());
        return ResponseEntity.ok(new AuthResponseDTO(token));
    } catch (BadCredentialsException ex) {
        return ResponseEntity.status(401).build();
    }
}

}
