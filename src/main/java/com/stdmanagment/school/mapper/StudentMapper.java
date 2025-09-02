package com.stdmanagment.school.mapper;

import com.stdmanagment.school.dto.StudentDto;
import com.stdmanagment.school.entity.Student;
import com.stdmanagment.school.entity.User;

public class StudentMapper {
	
	public static StudentDto toDTO(Student student) {
		StudentDto dto = new StudentDto();
        dto.setId(student.getId());
        dto.setFirstName(student.getFirstName());
        dto.setLastName(student.getLastName());
        dto.setDob(student.getDob());
        dto.setRollNumber(student.getRollNumber());
        dto.setStandard(student.getStandard());
        dto.setSection(student.getSection());
        dto.setUserId(student.getUser() != null ? student.getUser().getId() : null);
        return dto;
    }

    public static Student toEntity(StudentDto dto, User user) {
        Student student = new Student();
        student.setId(dto.getId());
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setDob(dto.getDob());
        student.setRollNumber(dto.getRollNumber());
        student.setStandard(dto.getStandard());
        student.setSection(dto.getSection());
        student.setUser(user);
        return student;
    }

}
