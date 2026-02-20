package app.taskmanager.controller;

import app.taskmanager.model.dto.RefreshTokenDTO;
import app.taskmanager.model.dto.UserCredentialsDTO;
import app.taskmanager.model.dto.JwtAuthentificationDTO;
import app.taskmanager.model.dto.UserDTO;
import app.taskmanager.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.naming.AuthenticationException;

@RequiredArgsConstructor
@RestController
@RequestMapping("/auth")
public class AuthController {

    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    private final UserService userService;

    @PostMapping("/registration")
    public ResponseEntity<Void> registerUser(@Valid @RequestBody UserDTO userDTO) {
        log.info("Called method registerUser");
        userService.addUser(userDTO);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/sign-in")
    public ResponseEntity<JwtAuthentificationDTO> singIn(@RequestBody UserCredentialsDTO userCredentialsDTO) {
        try {
            JwtAuthentificationDTO jwtAuthentificationDTO = userService.singIn(userCredentialsDTO);
            return ResponseEntity.ok(jwtAuthentificationDTO);
        } catch (AuthenticationException e) {
            throw new RuntimeException("Authentification failed" + e.getMessage());
        }
    }

    @PostMapping("/refresh")
    public JwtAuthentificationDTO refresh(@RequestBody RefreshTokenDTO refreshTokenDTO) throws Exception {
        return userService.refreshToken(refreshTokenDTO);
    }


}
