package com.stdmanagment.school.event;

import java.time.LocalDateTime;

public class TeacherEvent {
	private String type;           // CREATED, UPDATED, DELETED
    private Long teacherId;
    private String employeeCode;
    private LocalDateTime timestamp;

    public TeacherEvent() {}

    public TeacherEvent(String type, Long teacherId, String employeeCode, LocalDateTime timestamp) {
        this.type = type;
        this.teacherId = teacherId;
        this.employeeCode = employeeCode;
        this.timestamp = timestamp;
    }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Long getTeacherId() { return teacherId; }
    public void setTeacherId(Long teacherId) { this.teacherId = teacherId; }

    public String getEmployeeCode() { return employeeCode; }
    public void setEmployeeCode(String employeeCode) { this.employeeCode = employeeCode; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}