package app.taskmanager.model.dto;

import app.taskmanager.model.entity.Status;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.time.LocalDate;

@Data
public class TaskDTO {

    @NotBlank(message = "Task title cannot be empty")
    @Size(min = 3, max = 100, message = "Task title must be between 3 and 100 characters")
    private String taskTitle;

    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String taskDescription;

    @Future(message = "Deadline must be in the future")
    private LocalDate taskDeadLine;

    private String taskPriority;

}