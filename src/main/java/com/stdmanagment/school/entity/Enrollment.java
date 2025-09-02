package com.stdmanagment.school.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"student_id","course_id"}))
public class Enrollment {
	
		@Id 
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Long id;
		
		@ManyToOne(optional=false)
		private Student student;
		
		@ManyToOne(optional=false) 
		private Course course;
		
		private LocalDate enrolledOn = LocalDate.now();
		
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public Student getStudent() {
			return student;
		}
		public void setStudent(Student student) {
			this.student = student;
		}
		public Course getCourse() {
			return course;
		}
		public void setCourse(Course course) {
			this.course = course;
		}
		public LocalDate getEnrolledOn() {
			return enrolledOn;
		}
		public void setEnrolledOn(LocalDate enrolledOn) {
			this.enrolledOn = enrolledOn;
		}
		public Enrollment(Long id, Student student, Course course, LocalDate enrolledOn) {
			super();
			this.id = id;
			this.student = student;
			this.course = course;
			this.enrolledOn = enrolledOn;
		}
		public Enrollment() {
			super();
			// TODO Auto-generated constructor stub
		}
		
		
}
