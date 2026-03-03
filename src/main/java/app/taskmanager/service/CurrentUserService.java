package app.taskmanager.service;

import app.taskmanager.controller.AuthController;
import app.taskmanager.model.entity.User;
import app.taskmanager.security.CustomUserDetails;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class CurrentUserService {

    private static final Logger log = LoggerFactory.getLogger(CurrentUserService.class);

    public User getCurrentUser() {
        log.info("Method getCurrentUser called");
        CustomUserDetails userDetails = (CustomUserDetails) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();
        return userDetails.user();
    }

    public Long getCurrentUserId() {
        Long userId = getCurrentUser().getId();
        log.info("Method getCurrentUserId called with ID: {}", userId);
        return userId;
    }
}
