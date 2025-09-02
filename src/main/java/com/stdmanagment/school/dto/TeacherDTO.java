package com.stdmanagment.school.dto;


public class TeacherDTO {
	
	private Long id;
	private String firstName;
	private String lastName;
	
	private String employeeCode;
	private String subjectSpecialization;

	private Long userId;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmployeeCode() {
		return employeeCode;
	}

	public void setEmployeeCode(String employeeCode) {
		this.employeeCode = employeeCode;
	}

	public String getSubjectSpecialization() {
		return subjectSpecialization;
	}

	public void setSubjectSpecialization(String subjectSpecialization) {
		this.subjectSpecialization = subjectSpecialization;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public TeacherDTO(Long id, String firstName, String lastName, String employeeCode, String subjectSpecialization,
			Long userId) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.employeeCode = employeeCode;
		this.subjectSpecialization = subjectSpecialization;
		this.userId = userId;
	}

	public TeacherDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	

}
