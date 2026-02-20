package app.taskmanager.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DeleteAccountRequestDTO {
    @NotBlank(message = "Password is required")
    private String password;
}
