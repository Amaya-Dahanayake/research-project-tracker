package lk.ijse.cmjd.researchtracker.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UserDTO {
    private String id;
    private String username;
    private String password;
    private String fullName;
    private String role;
    private LocalDateTime createdAt;
}