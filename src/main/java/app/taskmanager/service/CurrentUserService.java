package app.taskmanager.service;

import app.taskmanager.model.entity.User;
import app.taskmanager.security.CustomUserDetails;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class CurrentUserService {

    public User getCurrentUser() {
        CustomUserDetails userDetails = (CustomUserDetails) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();
        return userDetails.user(); // или userDetails.getUser()
    }

    public Long getCurrentUserId() {
        return getCurrentUser().getId();
    }
}
