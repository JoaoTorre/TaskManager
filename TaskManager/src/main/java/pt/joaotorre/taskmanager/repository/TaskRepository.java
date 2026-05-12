package pt.joaotorre.taskmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pt.joaotorre.taskmanager.model.entity.Task;

import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByDeletedAtIsNull();

    Optional<Task> findByIdAndDeletedAtIsNull(Long id);
}
