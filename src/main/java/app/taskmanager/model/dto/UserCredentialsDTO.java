package app.taskmanager.model.dto;

import lombok.Data;

@Data
public class UserCredentialsDTO {
    private String email;
    private String password;
}
