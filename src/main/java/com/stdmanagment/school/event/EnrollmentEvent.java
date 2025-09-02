package com.stdmanagment.school.event;

public class EnrollmentEvent {
	private String eventType;  // ENROLLED or UNENROLLED
    private Long enrollmentId;
    private Long studentId;
    private Long courseId;
	public EnrollmentEvent() {
		super();
		// TODO Auto-generated constructor stub
	}
	public EnrollmentEvent(String eventType, Long enrollmentId, Long studentId, Long courseId) {
		super();
		this.eventType = eventType;
		this.enrollmentId = enrollmentId;
		this.studentId = studentId;
		this.courseId = courseId;
	}
	public String getEventType() {
		return eventType;
	}
	public void setEventType(String eventType) {
		this.eventType = eventType;
	}
	public Long getEnrollmentId() {
		return enrollmentId;
	}
	public void setEnrollmentId(Long enrollmentId) {
		this.enrollmentId = enrollmentId;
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
    
    

}
