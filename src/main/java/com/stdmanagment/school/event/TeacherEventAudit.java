package com.stdmanagment.school.event;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "teacher_event_audit")
public class TeacherEventAudit {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	private String eventType;
	    private Long teacherId;
	    private String employeeCode;
	    private LocalDateTime timestamp;

	    public TeacherEventAudit() {}

	    public TeacherEventAudit(String eventType, Long teacherId, String employeeCode, LocalDateTime timestamp) {
	        this.eventType = eventType;
	        this.teacherId = teacherId;
	        this.employeeCode = employeeCode;
	        this.timestamp = timestamp;
	    }

	    // Getters & Setters
	    public Long getId() { return id; }
	    public String getEventType() { return eventType; }
	    public void setEventType(String eventType) { this.eventType = eventType; }

	    public Long getTeacherId() { return teacherId; }
	    public void setTeacherId(Long teacherId) { this.teacherId = teacherId; }

	    public String getEmployeeCode() { return employeeCode; }
	    public void setEmployeeCode(String employeeCode) { this.employeeCode = employeeCode; }

	    public LocalDateTime getTimestamp() { return timestamp; }
	    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
	}
