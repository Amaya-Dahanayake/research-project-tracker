package lk.ijse.cmjd.researchtracker.controller;

import lk.ijse.cmjd.researchtracker.dto.AuthRequest;
import lk.ijse.cmjd.researchtracker.dto.AuthResponse;
import lk.ijse.cmjd.researchtracker.dto.UserDTO;
import lk.ijse.cmjd.researchtracker.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthenticationController {

    @Autowired
    private AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> register(@RequestBody UserDTO userDTO) {
        try {
            AuthResponse response = authService.register(userDTO);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest authRequest) {
        try {
            AuthResponse response = authService.login(authRequest);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}