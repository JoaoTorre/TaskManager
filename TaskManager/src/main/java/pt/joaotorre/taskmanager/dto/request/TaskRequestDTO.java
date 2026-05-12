package pt.joaotorre.taskmanager.dto.request;

import lombok.Data;

@Data
public class TaskRequestDTO {
    private String title;
    private String description;
}
