package app.taskmanager.model.dto;

import app.taskmanager.model.entity.Status;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TaskResponseDTO {
    private Long id;
    private String taskTitle;
    private String taskDescription;
    private Status taskStatus;
    private LocalDate taskDeadLine;  // Добавить
    private Long userId;
    private String userName;
}