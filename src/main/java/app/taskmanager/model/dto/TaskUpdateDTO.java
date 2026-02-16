package app.taskmanager.model.dto;

import app.taskmanager.model.entity.Status;
import lombok.Data;

@Data
public class TaskUpdateDTO {
    private String taskTitle;
    private String taskDescription;
    private Status taskStatus;
}
