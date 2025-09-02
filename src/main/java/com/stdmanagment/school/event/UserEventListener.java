package com.stdmanagment.school.event;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import com.stdmanagment.school.event.UserRegisteredEvent;

@Component
public class UserEventListener {

    @EventListener
    public void handleUserRegistered(UserRegisteredEvent event) {
        System.out.println("User registered: " + event.getUser().getEmail());
        
    }
}
