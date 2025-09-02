package com.stdmanagment.school.service;

import java.util.List;

import com.stdmanagment.school.dto.CourseDto;

public interface CourseService {

	CourseDto createCourse(CourseDto dto);
    CourseDto getCourseById(Long id);
    List<CourseDto> getAllCourses();
    CourseDto updateCourse(Long id, CourseDto dto);
    void deleteCourse(Long id);
}
