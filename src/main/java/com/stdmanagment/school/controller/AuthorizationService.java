package com.stdmanagment.school.controller;

import com.stdmanagment.school.entity.Student;
import com.stdmanagment.school.entity.User;
import com.stdmanagment.school.repository.StudentRepository;
import com.stdmanagment.school.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component("authz")  // used in @PreAuthorize
public class AuthorizationService {

    private final UserRepository userRepository;
    private final StudentRepository studentRepository;

    public AuthorizationService(UserRepository userRepository, StudentRepository studentRepository) {
        this.userRepository = userRepository;
        this.studentRepository = studentRepository;
    }
    public boolean isSelf(Long studentId) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated()) {
            return false;
        }

        String email = auth.getName(); // comes from JWT authentication

        return userRepository.findByEmail(email)
                .map((User user) -> studentRepository.findById(studentId)
                        .map((Student student) -> student.getUser().getId().equals(user.getId()))
                        .orElse(false)
                )
                .orElse(false);
    }
}
