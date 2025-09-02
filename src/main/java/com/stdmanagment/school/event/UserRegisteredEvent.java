package com.stdmanagment.school.event;

import org.springframework.context.ApplicationEvent;
import com.stdmanagment.school.entity.User;

public class UserRegisteredEvent extends ApplicationEvent {

    private final User user;

    public UserRegisteredEvent(User user) {
        super(user);   
        this.user = user;
    }

    public User getUser() {
        return user;
    }
}
