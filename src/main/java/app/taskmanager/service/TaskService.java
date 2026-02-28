package app.taskmanager.service;

import app.taskmanager.model.dto.TaskResponseDTO;
import app.taskmanager.model.dto.TaskUpdateDTO;
import app.taskmanager.model.entity.Status;
import app.taskmanager.model.entity.Task;
import app.taskmanager.model.dto.TaskDTO;
import app.taskmanager.model.entity.TaskPriority;
import app.taskmanager.model.entity.User;
import app.taskmanager.repository.TaskRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskService {


    private final TaskRepository taskRepository;
    private final CurrentUserService currentUserService;

    public TaskService(TaskRepository taskRepository, CurrentUserService currentUserService) {
        this.taskRepository = taskRepository;
        this.currentUserService = currentUserService;
    }

    public List<TaskResponseDTO> findAllUserTasks() {
        Long currentUserId = currentUserService.getCurrentUserId();

        return taskRepository.findByUserId(currentUserId)
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    public TaskResponseDTO findById(Long id) {
        Long currentUserId = currentUserService.getCurrentUserId();

        Task task = taskRepository.findByIdAndUserId(id, currentUserId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Task not found with id " + id + " or doesn't belong to you"));

        return mapToResponseDTO(task);
    }

    public List<TaskResponseDTO> findAllByTaskStatus(Status status) {
        Long currentUserId = currentUserService.getCurrentUserId();

        return taskRepository.findAllByUserIdAndTaskStatus(currentUserId, status)
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    public TaskResponseDTO createNewTask(TaskDTO taskDTO) {
        User currentUser = currentUserService.getCurrentUser();

        Task task = new Task();
        task.setTaskTitle(taskDTO.getTaskTitle());
        task.setTaskDescription(taskDTO.getTaskDescription());
        task.setTaskStatus(Status.NEW);
        task.setUser(currentUser);
        if (taskDTO.getTaskDeadLine() == null) {
            task.setTaskDeadLine(LocalDate.now().plusDays(2));
        } else {
            task.setTaskDeadLine(taskDTO.getTaskDeadLine());
        }
        if (taskDTO.getTaskPriority() == null) {
            task.setTaskPriority(TaskPriority.MEDIUM);
        } else {
            task.setTaskPriority(TaskPriority.valueOf(taskDTO.getTaskPriority()));
        }
        Task savedTask = taskRepository.save(task);
        return mapToResponseDTO(savedTask);
    }

    public TaskResponseDTO updateTask(Long id, TaskUpdateDTO taskUpdateDTO) {
        Long currentUserId = currentUserService.getCurrentUserId();

        Task task = taskRepository.findByIdAndUserId(id, currentUserId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Task not found with id " + id + " or doesn't belong to you"));

        if (taskUpdateDTO.getTaskTitle() != null) {
            task.setTaskTitle(taskUpdateDTO.getTaskTitle());
        }

        if (taskUpdateDTO.getTaskDescription() != null) {
            task.setTaskDescription(taskUpdateDTO.getTaskDescription());
        }

        if (taskUpdateDTO.getTaskStatus() != null) {
            task.setTaskStatus(taskUpdateDTO.getTaskStatus());
        }

        Task updatedTask = taskRepository.save(task);
        return mapToResponseDTO(updatedTask);
    }

    public TaskResponseDTO makeTaskCompleted(Long id) {
        Long currentUserId = currentUserService.getCurrentUserId();

        Task task = taskRepository.findByIdAndUserId(id, currentUserId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Task not found with id " + id + " or doesn't belong to you"));

        task.setTaskStatus(Status.COMPLETED);
        Task updatedTask = taskRepository.save(task);
        return mapToResponseDTO(updatedTask);
    }

    public void deleteTask(Long id) {
        Long currentUserId = currentUserService.getCurrentUserId();

        if (!taskRepository.existsByIdAndUserId(id, currentUserId)) {
            throw new EntityNotFoundException(
                    "Task not found with id " + id + " or doesn't belong to you");
        }

        taskRepository.deleteByIdAndUserId(id, currentUserId);
    }

    private TaskResponseDTO mapToResponseDTO(Task task) {
        TaskResponseDTO dto = new TaskResponseDTO();
        dto.setId(task.getId());
        dto.setTaskTitle(task.getTaskTitle());
        dto.setTaskDescription(task.getTaskDescription());
        dto.setTaskStatus(task.getTaskStatus());
        dto.setTaskPriority(task.getTaskPriority());
        dto.setTaskDeadLine(task.getTaskDeadLine());

        if (task.getUser() != null) {
            dto.setUserId(task.getUser().getId());
            dto.setUserName(task.getUser().getUserName());
        }

        return dto;
    }
}
