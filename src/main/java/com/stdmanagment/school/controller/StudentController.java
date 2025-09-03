package com.stdmanagment.school.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stdmanagment.school.dto.StudentDto;
import com.stdmanagment.school.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/students")
public class StudentController {
	@Autowired
	 private  StudentService studentService;
	
	 @PostMapping
	 @PreAuthorize("hasAnyRole('ADMIN','STUDENT')")
	 public ResponseEntity<StudentDto> create(@RequestBody @Valid StudentDto dto) {
	        return ResponseEntity.ok(studentService.createStudent(dto));
	    }

	 @GetMapping("/{id}")
	 @PreAuthorize("hasAnyRole('ADMIN','TEACHER') or (hasRole('STUDENT') and @authz.isSelfStudent(#id))")
	    public ResponseEntity<StudentDto> getById(@PathVariable Long id) {
	        return ResponseEntity.ok(studentService.getStudentById(id));
	    }

	    @GetMapping
	    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
	    public ResponseEntity<List<StudentDto>> getAll() {
	        return ResponseEntity.ok(studentService.getAllStudents());
	    }

	    @PutMapping("/{id}")
	    @PreAuthorize("hasRole('ADMIN') or (hasRole('STUDENT') and @authz.isSelfStudent(#id))")
	    public ResponseEntity<StudentDto> update(@PathVariable Long id, @RequestBody StudentDto dto) {
	        return ResponseEntity.ok(studentService.updateStudent(id, dto));
	    }

	    @DeleteMapping("/{id}")
	    @PreAuthorize("hasRole('ADMIN')")
	    public ResponseEntity<Void> delete(@PathVariable Long id) {
	        studentService.deleteStudent(id);
	        return ResponseEntity.noContent().build();
	    }
	    
	    @GetMapping("/profile")
	    public Map<String, String> getProfile(Authentication authentication) {
	        return Map.of(
	                "message", "Welcome Student!",
	                "username", authentication.getName()
	        );
	    }

	    @PostMapping("/register-course")
	    public Map<String, String> registerCourse(@RequestBody Map<String, String> request,
	                                              Authentication authentication) {
	        String course = request.get("course");
	        return Map.of(
	                "username", authentication.getName(),
	                "status", "Registered for course " + course
	        );
	    }

}
