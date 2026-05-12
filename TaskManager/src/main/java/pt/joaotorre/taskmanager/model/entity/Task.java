package pt.joaotorre.taskmanager.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import pt.joaotorre.taskmanager.model.enums.TaskStatus;

import java.time.LocalDateTime;

@Data
@Entity
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    @Enumerated(EnumType.STRING)
    private TaskStatus status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;
}
