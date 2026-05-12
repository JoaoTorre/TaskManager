package pt.joaotorre.taskmanager.service;

import org.springframework.stereotype.Service;
import pt.joaotorre.taskmanager.dto.request.TaskRequestDTO;
import pt.joaotorre.taskmanager.dto.response.TaskResponseDTO;
import pt.joaotorre.taskmanager.model.entity.Task;
import pt.joaotorre.taskmanager.model.enums.TaskStatus;
import pt.joaotorre.taskmanager.repository.TaskRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskService implements ITaskService{

    private final TaskRepository _taskRepository;

    public TaskService(TaskRepository taskRepository){
        this._taskRepository = taskRepository;
    }

    @Override
    public TaskResponseDTO createTask(TaskRequestDTO dto) {
        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setStatus(TaskStatus.TODO);
        task.setCreatedAt(LocalDateTime.now());

        Task saved = _taskRepository.save(task);

        return mapToDTO(saved);
    }

    @Override
    public List<TaskResponseDTO> getAllTasks() {
        return _taskRepository.findByDeletedAtIsNull()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public TaskResponseDTO getTaskById(Long id) {
        Task task = _taskRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        return mapToDTO(task);
    }

    @Override
    public TaskResponseDTO updateTask(Long id, TaskRequestDTO dto) {
        Task task = _taskRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setUpdatedAt(LocalDateTime.now());

        return mapToDTO(_taskRepository.save(task));
    }

    @Override
    public void deleteTask(Long id) {
        Task task = _taskRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setDeletedAt(LocalDateTime.now());
        _taskRepository.save(task);
    }

    private TaskResponseDTO mapToDTO(Task task) {
        TaskResponseDTO dto = new TaskResponseDTO();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setStatus(task.getStatus());
        return dto;
    }
}
