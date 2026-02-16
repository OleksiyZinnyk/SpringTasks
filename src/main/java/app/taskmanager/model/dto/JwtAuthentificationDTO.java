package app.taskmanager.model.dto;

import lombok.Data;

@Data
public class JwtAuthentificationDTO {
    private String token;
    private String refreshToken;
}
