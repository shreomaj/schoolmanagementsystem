package com.stdmanagment.school.schedular;

import java.time.LocalDateTime;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.stdmanagment.school.service.UserService;

@Component
public class UserCleanupScheduler {

    private final UserService userService;

    public UserCleanupScheduler(UserService userService) {
        this.userService = userService;
    }

    
    @Scheduled(cron = "0 0 2 * * ?")
    public void disableInactiveUsersNightly() {
        LocalDateTime cutoff = LocalDateTime.now().minusDays(30); 
        userService.disableInactiveUsers(cutoff);
        System.out.println("Nightly cleanup job executed. Inactive users disabled.");
    }
}