package com.stdmanagment.school.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;

public class EnrollmentDto {

	private Long id;
    @NotNull(message = "Student ID is required")
    private Long studentId;

    @NotNull(message = "Course ID is required")
    private Long courseId;

    private LocalDate enrolledOn = LocalDate.now();

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getStudentId() {
		return studentId;
	}

	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}

	public Long getCourseId() {
		return courseId;
	}

	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}

	public LocalDate getEnrolledOn() {
		return enrolledOn;
	}

	public void setEnrolledOn(LocalDate enrolledOn) {
		this.enrolledOn = enrolledOn;
	}

	public EnrollmentDto(Long id, @NotNull(message = "Student ID is required") Long studentId,
			@NotNull(message = "Course ID is required") Long courseId, LocalDate enrolledOn) {
		super();
		this.id = id;
		this.studentId = studentId;
		this.courseId = courseId;
		this.enrolledOn = enrolledOn;
	}
    
}
