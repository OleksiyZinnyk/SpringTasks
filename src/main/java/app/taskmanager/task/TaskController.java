package app.taskmanager.task;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task")
public class TaskController {

    private static final Logger log = LoggerFactory.getLogger(TaskController.class);

    TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/allTasks")
    public List<Task> getAllTasks() {
        log.info("Called getAllTasks method");
        return taskService.findAll();
    }

    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable("id") Long id) {
        log.info("Called getTaskById method");
        return taskService.findById(id);
    }

    @GetMapping("/toDoTasks")
    public List<Task> getTasksToDo() {
        log.info("Called getTasksToDo method");
        return taskService.findAllByTaskStatus(Status.NEW);
    }

    @PostMapping
    public Task createTask(@Valid @RequestBody TaskDTO taskDTO) {
        log.info("Called createTask method");
        return taskService.createNewTask(taskDTO);
    }

    @PutMapping("/{id}")
    public Task makeTaskCompleted(@PathVariable("id") Long id) {
        log.info("Called makeTaskCompleted method");
        return taskService.makeTaskCompleted(id);
    }
}
