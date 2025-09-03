package com.stdmanagment.school.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import com.stdmanagment.school.config.CustomUser;
import com.stdmanagment.school.repository.CourseRepository;
import com.stdmanagment.school.repository.StudentRepository;
import com.stdmanagment.school.repository.TeacherRepository;

@Component("authz")
public class AuthorizationService {
	@Autowired
	private StudentRepository studentRepository;
	@Autowired
	private TeacherRepository teacherRepository;
	@Autowired
	private CourseRepository courseRepository;

	public boolean isSelfTeacherForCourse(Long courseId) {
	    Authentication auth = SecurityContextHolder.getContext().getAuthentication();
	    if (auth == null || !(auth.getPrincipal() instanceof CustomUser)) {
	        return false;
	    }
	    CustomUser currentUser = (CustomUser) auth.getPrincipal();
	    Long userId = currentUser.getUser().getId();

	    return courseRepository.findById(courseId)
	            .map(course -> course.getTeacher().getUser().getId().equals(userId))
	            .orElse(false);
	}
	
    public boolean isSelfUser(Long userId) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !(auth.getPrincipal() instanceof CustomUser)) {
            return false;
        }
        CustomUser currentUser = (CustomUser) auth.getPrincipal();
        return currentUser.getId().equals(userId);
    }
    public boolean hasRole(String role) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) return false;
        return auth.getAuthorities().stream()
                .anyMatch(granted -> granted.getAuthority().equals("ROLE_" + role));
    }
    public boolean isSelfStudent(Long studentId) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !(auth.getPrincipal() instanceof CustomUser)) {
            return false;
        }
        CustomUser currentUser = (CustomUser) auth.getPrincipal();
        Long userId = currentUser.getUser().getId();

        return studentRepository.findById(studentId)
                .map(student -> student.getUser().getId().equals(userId))
                .orElse(false);
    }
    public boolean isSelfTeacher(Long teacherId) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !(auth.getPrincipal() instanceof CustomUser)) {
            return false;
        }
        CustomUser currentUser = (CustomUser) auth.getPrincipal();
        Long userId = currentUser.getUser().getId();

        return teacherRepository.findById(teacherId)
                .map(teacher -> teacher.getUser().getId().equals(userId))
                .orElse(false);
    }
}
