package TaskManager.project.Repository;

import TaskManager.project.JPA.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}