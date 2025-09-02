package com.stdmanagment.school.service;

import java.util.List;
import java.util.Optional;

import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties.Pageable;
import org.springframework.data.domain.Page;

import com.stdmanagment.school.dto.TeacherDTO;

public interface TeacherService {
	
	TeacherDTO createTeacher(TeacherDTO dto);
	TeacherDTO getTeacherById(Long id);
    List<TeacherDTO> getAllTeachers();
    TeacherDTO updateTeacher(Long id, TeacherDTO dto);
    void deleteTeacher(Long id);

}
