package app.taskmanager.model.dto;

import app.taskmanager.model.entity.Status;
import app.taskmanager.model.entity.TaskPriority;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TaskResponseDTO {
    private Long id;
    private String taskTitle;
    private String taskDescription;
    private Status taskStatus;
    private TaskPriority taskPriority;
    private LocalDate taskDeadLine;
    private Long userId;
    private String userName;
}