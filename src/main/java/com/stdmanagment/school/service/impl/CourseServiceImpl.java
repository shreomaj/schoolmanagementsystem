package com.stdmanagment.school.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.stdmanagment.school.dto.CourseDto;
import com.stdmanagment.school.entity.Course;
import com.stdmanagment.school.entity.Teacher;
import com.stdmanagment.school.event.CourseEvent;
import com.stdmanagment.school.event.CourseEventProducer;
import com.stdmanagment.school.repository.CourseRepository;
import com.stdmanagment.school.repository.TeacherRepository;
import com.stdmanagment.school.service.CourseService;

import jakarta.transaction.Transactional;
@Service
@Transactional
public class CourseServiceImpl implements CourseService {

	@Autowired
	private  CourseRepository courseRepository;
	@Autowired
    private  TeacherRepository teacherRepository;
	@Autowired
	private  CourseEventProducer eventProducer;

	
	 private CourseDto mapToDto(Course course) {
	        CourseDto dto = new CourseDto();
	        dto.setId(course.getId());
	        dto.setCode(course.getCode());
	        dto.setTitle(course.getTitle());
	        dto.setDescription(course.getDescription());
	        dto.setTeacherId(course.getTeacher().getId());
	        return dto;
	    }

	    private Course mapToEntity(CourseDto dto) {
	        Teacher teacher = teacherRepository.findById(dto.getTeacherId())
	                .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + dto.getTeacherId()));

	        Course course = new Course();
	        course.setId(dto.getId());
	        course.setCode(dto.getCode());
	        course.setTitle(dto.getTitle());
	        course.setDescription(dto.getDescription());
	        course.setTeacher(teacher);
	        return course;
	    }
	@Override
	public CourseDto createCourse(CourseDto dto) {
		if (courseRepository.existsByCode(dto.getCode())) {
            throw new RuntimeException("Course code already exists: " + dto.getCode());
        }
		 Course saved = courseRepository.save(mapToEntity(dto));

	        // 🔥 Publish CREATED event
	        eventProducer.publishEvent(new CourseEvent(
	                "CREATED",
	                saved.getId(),
	                saved.getCode(),
	                saved.getTitle(),
	                saved.getTeacher().getId()
	        ));

	        return mapToDto(saved);
	}

	@Override
	public CourseDto getCourseById(Long id) {
		return courseRepository.findById(id)
                .map(this::mapToDto)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));
	}

	@Override
	public List<CourseDto> getAllCourses() {
		 return courseRepository.findAll().stream()
	                .map(this::mapToDto)
	                .collect(Collectors.toList());
	}

	@Override
	public CourseDto updateCourse(Long id, CourseDto dto) {

	        Course existing = courseRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));

	        Teacher teacher = teacherRepository.findById(dto.getTeacherId())
	                .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + dto.getTeacherId()));

	        existing.setCode(dto.getCode());
	        existing.setTitle(dto.getTitle());
	        existing.setDescription(dto.getDescription());
	        existing.setTeacher(teacher);

	        Course updated = courseRepository.save(existing);
	        eventProducer.publishEvent(new CourseEvent(
	                "UPDATED",
	                updated.getId(),
	                updated.getCode(),
	                updated.getTitle(),
	                updated.getTeacher().getId()
	        ));

	        return mapToDto(updated);
	}

	@Override
	public void deleteCourse(Long id) {

		 Course existing = courseRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));

	        courseRepository.deleteById(id);
	        // 🔥 Publish DELETED event
	        eventProducer.publishEvent(new CourseEvent(
	                "DELETED",
	                existing.getId(),
	                existing.getCode(),
	                existing.getTitle(),
	                existing.getTeacher().getId()
	        ));
	}

}
