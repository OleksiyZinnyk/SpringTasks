package app.taskmanager.service;

import app.taskmanager.model.dto.RefreshTokenDTO;
import app.taskmanager.model.dto.UserCredentialsDTO;
import app.taskmanager.model.dto.JwtAuthentificationDTO;
import app.taskmanager.model.entity.User;
import app.taskmanager.model.dto.UserDTO;
import app.taskmanager.repository.TaskRepository;
import app.taskmanager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.naming.AuthenticationException;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final CurrentUserService currentUserService;
    private final TaskRepository taskRepository;

    public User addUser(UserDTO userDTO) {
        String encodedPassword = passwordEncoder.encode(userDTO.getPassword());

        User user = new User(
                userDTO.getUserName(),
                userDTO.getEmail(),
                encodedPassword
        );
        return userRepository.save(user);
    }

    public JwtAuthentificationDTO singIn(UserCredentialsDTO userCredentialsDTO) throws AuthenticationException {
        User user = findByCredentials(userCredentialsDTO);
        return jwtService.generateAuthToken(user.getEmail());
    }

    public JwtAuthentificationDTO refreshToken(RefreshTokenDTO refreshTokenDTO) throws Exception {
        String refreshToken = refreshTokenDTO.getRefreshToken();
        if (refreshToken != null && jwtService.validateJwtToken(refreshToken)) {
            User user = findByEmail(jwtService.getEmailFromToken(refreshToken));
            return jwtService.refreshBaseToken(user.getEmail(), refreshToken);
        }
        throw new org.apache.tomcat.websocket.AuthenticationException("Invalid refresh token");
    }

    public User findByCredentials(UserCredentialsDTO userCredentialsDTO) throws AuthenticationException {
        Optional<User> optionalUser = userRepository.findByEmail(userCredentialsDTO.getEmail());
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            if (passwordEncoder.matches(userCredentialsDTO.getPassword(), user.getPassword())) {
                return user;
            }
        }
        throw new AuthenticationException("Email or password is incorrect");
    }

    private User findByEmail(String email) throws Exception {
        return userRepository.findByUserName(email).orElseThrow(() -> new Exception(String.format("User with email %% not found", email)));
    }

    @Transactional
    public void deleteCurrentUser(String password) throws AuthenticationException {
        User currentUser = currentUserService.getCurrentUser();

        if (!passwordEncoder.matches(password, currentUser.getPassword())) {
            throw new AuthenticationException("Invalid password");
        }

        taskRepository.deleteByUserId(currentUser.getId());

        userRepository.delete(currentUser);

        SecurityContextHolder.clearContext();
    }
}