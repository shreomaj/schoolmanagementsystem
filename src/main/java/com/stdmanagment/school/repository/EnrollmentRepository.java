package com.stdmanagment.school.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stdmanagment.school.entity.Enrollment;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> { 
	List<Enrollment> findByStudentId(Long studentId);
	 Optional<Enrollment> findByStudentIdAndCourseId(Long studentId, Long courseId);
	 boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);
	 List<Enrollment> findByCourseId(Long courseId);
	 List<Enrollment> findByEnrolledOnBefore(LocalDate date);
}
