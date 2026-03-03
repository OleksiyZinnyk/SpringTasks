package app.taskmanager.controller;

import app.taskmanager.model.dto.TaskResponseDTO;
import app.taskmanager.model.dto.TaskUpdateDTO;
import app.taskmanager.model.entity.Status;
import app.taskmanager.model.entity.Task;
import app.taskmanager.model.dto.TaskDTO;
import app.taskmanager.service.TaskService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private static final Logger log = LoggerFactory.getLogger(TaskController.class);

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<TaskResponseDTO> createTask(@RequestBody @Valid TaskDTO taskDTO) {
        log.info("REST request - POST /tasks called");
        TaskResponseDTO createdTask = taskService.createNewTask(taskDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTask);
    }

    @GetMapping
    public ResponseEntity<List<TaskResponseDTO>> getAllUserTasks() {
        log.info("REST request - GET /tasks called");
        List<TaskResponseDTO> tasks = taskService.findAllUserTasks();
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> getTaskById(@PathVariable Long id) {
        log.info("REST request - GET /{id} called");
        TaskResponseDTO task = taskService.findById(id);
        return ResponseEntity.ok(task);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<TaskResponseDTO>> getTasksByStatus(@PathVariable Status status) {
        log.info("REST request - GET /status/{status} called");
        List<TaskResponseDTO> tasks = taskService.findAllByTaskStatus(status);
        return ResponseEntity.ok(tasks);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> updateTask(
            @PathVariable Long id,
            @RequestBody @Valid TaskUpdateDTO taskUpdateDTO) {
        log.info("REST request - PUT /{id} called");
        TaskResponseDTO updatedTask = taskService.updateTask(id, taskUpdateDTO);
        return ResponseEntity.ok(updatedTask);
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<TaskResponseDTO> completeTask(@PathVariable Long id) {
        log.info("REST request - PATCH /{id}/complete called");
        TaskResponseDTO completedTask = taskService.makeTaskCompleted(id);
        return ResponseEntity.ok(completedTask);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        log.info("REST request - DELETE /{id} called");
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<String> handleNotFound(EntityNotFoundException e) {
        log.info("handleNotFound called");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }
}