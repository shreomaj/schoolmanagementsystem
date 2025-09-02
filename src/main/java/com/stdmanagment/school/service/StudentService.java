package com.stdmanagment.school.service;

import java.util.List;

import com.stdmanagment.school.dto.StudentDto;

public interface StudentService {
	StudentDto createStudent(StudentDto studentDTO);
	StudentDto getStudentById(Long id);
    List<StudentDto> getAllStudents();
    StudentDto updateStudent(Long id, StudentDto studentDTO);
    void deleteStudent(Long id);

}
