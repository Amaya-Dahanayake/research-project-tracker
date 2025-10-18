package lk.ijse.cmjd.researchtracker.service;

import lk.ijse.cmjd.researchtracker.config.JwtUtil;
import lk.ijse.cmjd.researchtracker.dto.AuthRequest;
import lk.ijse.cmjd.researchtracker.dto.AuthResponse;
import lk.ijse.cmjd.researchtracker.dto.UserDTO;
import lk.ijse.cmjd.researchtracker.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public AuthResponse login(AuthRequest authRequest) {
        Optional<User> userOptional = userService.findByUsername(authRequest.getUsername());
        
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            if (passwordEncoder.matches(authRequest.getPassword(), user.getPassword())) {
                String token = jwtUtil.generateToken(user.getUsername(), user.getRole().name(), user.getFullName());
                return new AuthResponse(token, user.getUsername(), user.getRole().name(), user.getFullName());
            }
        }
        throw new CustomException("Invalid username or password");
    }

    public AuthResponse register(UserDTO userDTO) {
        // Set default role to MEMBER if not provided
        if (userDTO.getRole() == null) {
            userDTO.setRole("MEMBER");
        }
        
        User user = userService.registerUser(userDTO);
        String token = jwtUtil.generateToken(user.getUsername(), user.getRole().name(), user.getFullName());
        return new AuthResponse(token, user.getUsername(), user.getRole().name(), user.getFullName());
    }
}