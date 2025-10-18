package lk.ijse.cmjd.researchtracker.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class DocumentDTO {
    private String id;
    private String projectId;
    private String title;
    private String description;
    private String urlOrPath;
    private String uploadedById;
    private String uploadedByName;
    private LocalDateTime uploadedAt;
}

