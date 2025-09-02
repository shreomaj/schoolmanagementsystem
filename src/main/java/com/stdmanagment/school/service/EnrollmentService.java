package com.stdmanagment.school.service;

import java.util.List;

import com.stdmanagment.school.dto.EnrollmentDto;

public interface EnrollmentService {
	 EnrollmentDto enrollStudent(Long studentId, Long courseId);
	 List<EnrollmentDto> getEnrollmentsByStudent(Long studentId);
	 List<EnrollmentDto> getEnrollmentsByCourse(Long courseId);
	 void unenrollStudent(Long studentId, Long courseId);

}
