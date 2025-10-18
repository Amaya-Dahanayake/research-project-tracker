package lk.ijse.cmjd.researchtracker.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class MilestoneDTO {
    private String id;
    private String projectId;
    private String title;
    private String description;
    private LocalDate dueDate;
    private Boolean isCompleted;
    private String createdById;
    private String createdByName;
    private LocalDateTime createdAt;
}