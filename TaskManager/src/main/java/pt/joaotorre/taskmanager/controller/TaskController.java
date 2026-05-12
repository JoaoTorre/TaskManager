package pt.joaotorre.taskmanager.controller;

import org.springframework.web.bind.annotation.*;
import pt.joaotorre.taskmanager.dto.request.TaskRequestDTO;
import pt.joaotorre.taskmanager.dto.response.TaskResponseDTO;
import pt.joaotorre.taskmanager.service.ITaskService;

import java.util.List;

@RestController
@RequestMapping("api/tasks")
public class TaskController {

    private final ITaskService _taskService;

    public TaskController(ITaskService taskService) {
        this._taskService = taskService;
    }

    @PostMapping
    public TaskResponseDTO create(@RequestBody TaskRequestDTO dto) {
        return _taskService.createTask(dto);
    }

    @GetMapping
    public List<TaskResponseDTO> getAll() {
        return _taskService.getAllTasks();
    }

    @GetMapping("/{id}")
    public TaskResponseDTO getById(@PathVariable Long id) {
        return _taskService.getTaskById(id);
    }

    @PutMapping("/{id}")
    public TaskResponseDTO update(@PathVariable Long id, @RequestBody TaskRequestDTO dto) {
        return _taskService.updateTask(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        _taskService.deleteTask(id);
    }
}
