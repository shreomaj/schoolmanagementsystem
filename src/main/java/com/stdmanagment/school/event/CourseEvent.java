package com.stdmanagment.school.event;

public class CourseEvent {

	private String eventType;   // CREATED, UPDATED, DELETED
    private Long courseId;
    private String courseCode;
    private String title;
    private Long teacherId;

    public CourseEvent() {}
    public CourseEvent(String eventType, Long courseId, String courseCode, String title, Long teacherId) {
        this.eventType = eventType;
        this.courseId = courseId;
        this.courseCode = courseCode;
        this.title = title;
        this.teacherId = teacherId;
    }

    // Getters & Setters
    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }

    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }

    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Long getTeacherId() { return teacherId; }
    public void setTeacherId(Long teacherId) { this.teacherId = teacherId; }
}
