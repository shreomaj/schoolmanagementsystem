package com.stdmanagment.school.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stdmanagment.school.dto.EnrollmentDto;
import com.stdmanagment.school.service.EnrollmentService;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {
	@Autowired
	private EnrollmentService enrollmentService;
	
	@PostMapping("/{studentId}/{courseId}")
	@PreAuthorize("hasRole('ADMIN') or (hasRole('STUDENT') and @authz.isSelfStudent(#studentId))")
	public ResponseEntity<EnrollmentDto> enrollStudent(@PathVariable Long studentId, @PathVariable Long courseId) {
	    return ResponseEntity.ok(enrollmentService.enrollStudent(studentId, courseId));
	}

	@GetMapping("/student/{studentId}")
	@PreAuthorize("hasRole('ADMIN') or (hasRole('STUDENT') and @authz.isSelfStudent(#studentId))")
	public ResponseEntity<List<EnrollmentDto>> getEnrollmentsByStudent(@PathVariable Long studentId) {
	    return ResponseEntity.ok(enrollmentService.getEnrollmentsByStudent(studentId));
	}
	@GetMapping("/course/{courseId}")
	@PreAuthorize("hasRole('ADMIN') or hasRole('TEACHER')")
	public ResponseEntity<List<EnrollmentDto>> getEnrollmentsByCourse(@PathVariable Long courseId) {
	     return ResponseEntity.ok(enrollmentService.getEnrollmentsByCourse(courseId));
	}

	@DeleteMapping("/{studentId}/{courseId}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Void> unenrollStudent(@PathVariable Long studentId,@PathVariable Long courseId) {
	      enrollmentService.unenrollStudent(studentId, courseId);
	      return ResponseEntity.noContent().build();
	}

}
