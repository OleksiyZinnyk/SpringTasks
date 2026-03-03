package app.taskmanager.controller;

import app.taskmanager.model.dto.DeleteAccountRequestDTO;
import app.taskmanager.model.dto.UserDTO;
import app.taskmanager.service.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.naming.AuthenticationException;

@RestController
@RequestMapping("/user")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @DeleteMapping("/delete")
    public ResponseEntity<Void> deleteAccount(@RequestBody @Valid DeleteAccountRequestDTO request) throws AuthenticationException {
        log.info("REST request - DELETE /delete called");
        userService.deleteCurrentUser(request.getPassword());
        return ResponseEntity.noContent().build();
    }
}