package app.taskmanager.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "tasks")
@Data
@AllArgsConstructor
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String taskTitle;

    private String taskDescription;

    @Enumerated(EnumType.STRING)
    private Status taskStatus;

    @Enumerated(EnumType.STRING)
    private TaskPriority taskPriority;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private LocalDate taskDeadLine;

    public Task() {
    }

    public Task(String taskTitle, String taskDescription, Status taskStatus, TaskPriority taskPriority, LocalDate taskDeadLine) {
        this.taskTitle = taskTitle;
        this.taskDescription = taskDescription;
        this.taskStatus = taskStatus;
        this.taskDeadLine = taskDeadLine;
        this.taskPriority = taskPriority;
    }
}
