package app.taskmanager.task;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TaskService {


    TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    public Task findById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Not found task with id" + id));
    }

    public List<Task> findAllByTaskStatus(Status status) {
        return taskRepository.findAllByTaskStatus(status);
    }

    public Task createNewTask(TaskDTO taskDTO) {
        Task task = new Task();
        task.setTaskTitle(taskDTO.getTaskTitle());
        task.setTaskDescription(taskDTO.getTaskDescription());
        task.setTaskStatus(Status.NEW);
        task.setTaskDeadLine(taskDTO.getTaskDeadLine() != null ?
                taskDTO.getTaskDeadLine() : LocalDate.now().plusWeeks(1));

        return taskRepository.save(task);
    }

    public Task makeTaskCompleted(Long id) {
        var taskEntity = taskRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Task with that id not found"));

        taskEntity.setTaskStatus(Status.COMPLETED);
        return taskRepository.save(taskEntity);
    }
}
