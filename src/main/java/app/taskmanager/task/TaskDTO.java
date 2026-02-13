package app.taskmanager.task;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class TaskDTO {

    @NotBlank(message = "Cannot be empty")
    private String taskTitle;
    @Size(max = 500)
    private String taskDescription;
    @Future(message = "Must be in future")
    private LocalDate taskDeadLine;

    public String getTaskTitle() {
        return taskTitle;
    }

    public void setTaskTitle(String taskTitle) {
        this.taskTitle = taskTitle;
    }

    public String getTaskDescription() {
        return taskDescription;
    }

    public void setTaskDescription(String taskDescription) {
        this.taskDescription = taskDescription;
    }

    public LocalDate getTaskDeadLine() {
        return taskDeadLine;
    }

    public void setTaskDeadLine(LocalDate taskDeadLine) {
        this.taskDeadLine = taskDeadLine;
    }
}
