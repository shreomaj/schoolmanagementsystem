package com.stdmanagment.school.event;

import java.time.LocalDateTime;

public class StudentEvent {
	private String type;   // e.g., CREATED, UPDATED, DELETED
    private Long studentId;
    private String rollNumber;
    private LocalDateTime timestamp;

    public StudentEvent(String type, Long studentId, String rollNumber, LocalDateTime timestamp) {
        this.type = type;
        this.studentId = studentId;
        this.rollNumber = rollNumber;
        this.timestamp = timestamp;
    }

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Long getStudentId() {
		return studentId;
	}

	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}

	public String getRollNumber() {
		return rollNumber;
	}

	public void setRollNumber(String rollNumber) {
		this.rollNumber = rollNumber;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}


}
