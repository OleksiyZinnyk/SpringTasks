package app.taskmanager.task;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String taskTitle;
    private String taskDescription;
    @Enumerated(EnumType.STRING)
    private Status taskStatus;
    private LocalDate taskDeadLine;

    public Task() {
    }

    public Task(Long id, String taskTitle, String taskDescription, Status taskStatus, LocalDate taskDeadLine) {
        this.id = id;
        this.taskTitle = taskTitle;
        this.taskDescription = taskDescription;
        this.taskStatus = taskStatus;
        this.taskDeadLine = taskDeadLine;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public Status getTaskStatus() {
        return taskStatus;
    }

    public void setTaskStatus(Status taskStatus) {
        this.taskStatus = taskStatus;
    }

    public LocalDate getTaskDeadLine() {
        return taskDeadLine;
    }

    public void setTaskDeadLine(LocalDate taskDeadLine) {
        this.taskDeadLine = taskDeadLine;
    }
}
