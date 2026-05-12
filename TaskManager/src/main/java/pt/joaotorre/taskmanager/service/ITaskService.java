package pt.joaotorre.taskmanager.service;

import pt.joaotorre.taskmanager.dto.request.TaskRequestDTO;
import pt.joaotorre.taskmanager.dto.response.TaskResponseDTO;

import java.util.List;

public interface ITaskService {
    TaskResponseDTO createTask(TaskRequestDTO dto);

    List<TaskResponseDTO> getAllTasks();

    TaskResponseDTO getTaskById(Long id);

    TaskResponseDTO updateTask(Long id, TaskRequestDTO dto);

    void deleteTask(Long id);
}
