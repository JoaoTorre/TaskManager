package pt.joaotorre.taskmanager.dto.response;

import lombok.Data;
import pt.joaotorre.taskmanager.model.enums.TaskStatus;

@Data
public class TaskResponseDTO {
    private Long id;
    private String title;
    private String description;
    private TaskStatus status;
}
