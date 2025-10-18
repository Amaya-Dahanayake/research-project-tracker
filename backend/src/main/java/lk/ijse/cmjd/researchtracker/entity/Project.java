package lk.ijse.cmjd.researchtracker.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
public class Project {
    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;
    
    private String title;
    private String summary;
    
    @Enumerated(EnumType.STRING)
    private ProjectStatus status;
    
    @ManyToOne
    @JoinColumn(name = "pi_id")
    private User pi;
    
    private String tags;
    private LocalDate startDate;
    private LocalDate endDate;
    
    @CreationTimestamp
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    private LocalDateTime updatedAt;
    
    public enum ProjectStatus {
        PLANNING, ACTIVE, ON_HOLD, COMPLETED, ARCHIVED
    }
}