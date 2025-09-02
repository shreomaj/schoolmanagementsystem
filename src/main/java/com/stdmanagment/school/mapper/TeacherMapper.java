package com.stdmanagment.school.mapper;


import com.stdmanagment.school.dto.TeacherDTO;
import com.stdmanagment.school.entity.Student;
import com.stdmanagment.school.entity.Teacher;
import com.stdmanagment.school.entity.User;

public class TeacherMapper {
	public static TeacherDTO toDTO(Teacher teacher) {
		TeacherDTO dto = new TeacherDTO();
	        dto.setId(teacher.getId());
	        dto.setFirstName(teacher.getFirstName());
	        dto.setLastName(teacher.getLastName());
	        dto.setEmployeeCode(teacher.getEmployeeCode());
	        dto.setSubjectSpecialization(teacher.getSubjectSpecialization());
	        dto.setUserId(teacher.getUser().getId());
	        return dto;
    }


	 public static Teacher toEntity(TeacherDTO dto, User user) {
		 Teacher teacher = new Teacher();
		 teacher.setId(dto.getId());
	        teacher.setFirstName(dto.getFirstName());
	        teacher.setLastName(dto.getLastName());
	        teacher.setEmployeeCode(dto.getEmployeeCode());
	        teacher.setSubjectSpecialization(dto.getSubjectSpecialization());
	        teacher.setUser(user);
	        return teacher;
	    }

}
