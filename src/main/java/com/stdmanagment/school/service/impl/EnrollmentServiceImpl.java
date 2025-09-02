package com.stdmanagment.school.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.stdmanagment.school.dto.EnrollmentDto;
import com.stdmanagment.school.entity.Course;
import com.stdmanagment.school.entity.Enrollment;
import com.stdmanagment.school.entity.Student;
import com.stdmanagment.school.event.EnrollmentEvent;
import com.stdmanagment.school.event.EnrollmentEventProducer;
import com.stdmanagment.school.repository.CourseRepository;
import com.stdmanagment.school.repository.EnrollmentRepository;
import com.stdmanagment.school.repository.StudentRepository;
import com.stdmanagment.school.service.EnrollmentService;


@Service
@Transactional
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentEventProducer eventProducer;

    public EnrollmentServiceImpl(EnrollmentRepository enrollmentRepository,
                                 StudentRepository studentRepository,
                                 CourseRepository courseRepository,
                                 EnrollmentEventProducer eventProducer) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.eventProducer = eventProducer;
    }

    private EnrollmentDto mapToDto(Enrollment enrollment) {
        return new EnrollmentDto(
                enrollment.getId(),
                enrollment.getStudent().getId(),
                enrollment.getCourse().getId(),
                enrollment.getEnrolledOn()
        );
    }

    @Override
    @Cacheable(value = "enrollments", key = "{#studentId, #courseId}")
    public EnrollmentDto enrollStudent(Long studentId, Long courseId) {
        if (enrollmentRepository.existsByStudentIdAndCourseId(studentId, courseId)) {
            throw new RuntimeException("Student already enrolled in this course.");
        }

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);

        Enrollment saved = enrollmentRepository.save(enrollment);

        // Publish event
        eventProducer.publishEvent(new EnrollmentEvent(
                "ENROLLED",
                saved.getId(),
                studentId,
                courseId
        ));

        return mapToDto(saved);
    }

    @Override
    @Cacheable(value = "enrollments", key = "'student-' + #studentId")
    public List<EnrollmentDto> getEnrollmentsByStudent(Long studentId) {
        return enrollmentRepository.findByStudentId(studentId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Cacheable(value = "enrollments", key = "'course-' + #courseId")
    public List<EnrollmentDto> getEnrollmentsByCourse(Long courseId) {
        return enrollmentRepository.findByCourseId(courseId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    @CacheEvict(value = "enrollments", allEntries = true)
    public void unenrollStudent(Long studentId, Long courseId) {
        Enrollment enrollment = enrollmentRepository.findByStudentIdAndCourseId(studentId, courseId)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));
        enrollmentRepository.delete(enrollment);

        eventProducer.publishEvent(new EnrollmentEvent(
                "UNENROLLED",
                enrollment.getId(),
                studentId,
                courseId
        ));
    }
}