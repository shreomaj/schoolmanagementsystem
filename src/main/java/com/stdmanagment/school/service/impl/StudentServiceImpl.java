package com.stdmanagment.school.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.stdmanagment.school.dto.StudentDto;
import com.stdmanagment.school.dto.exception.ResourceNotFoundException;
import com.stdmanagment.school.entity.Student;

import com.stdmanagment.school.entity.User;
import com.stdmanagment.school.event.StudentEvent;
import com.stdmanagment.school.event.StudentEventProducer;
import com.stdmanagment.school.mapper.StudentMapper;
import com.stdmanagment.school.repository.StudentRepository;
import com.stdmanagment.school.repository.UserRepository;
import com.stdmanagment.school.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private StudentEventProducer eventProducer;

    @CacheEvict(value = {"students","students_list"}, allEntries = true)
    public StudentDto createStudent(StudentDto dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + dto.getUserId()));

        Student student = StudentMapper.toEntity(dto, user);
        Student saved = studentRepository.save(student);

        eventProducer.publish(new StudentEvent(
                "CREATED",
                saved.getId(),
                saved.getRollNumber(),
                LocalDateTime.now()
        ));

        return StudentMapper.toDTO(saved);
    }

    @Cacheable(value = "students", key = "#id")
    public StudentDto getStudentById(Long id) {
    	Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        return StudentMapper.toDTO(student);
    }

   // @Override
    @Cacheable(value = "students_list")
    public List<StudentDto> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(StudentMapper::toDTO)
                .collect(Collectors.toList());
    }

   // @Override
    @CacheEvict(value = {"students","students_list"}, allEntries = true)
    public StudentDto updateStudent(Long id, StudentDto dto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setDob(dto.getDob());
        student.setRollNumber(dto.getRollNumber());
        student.setStandard(dto.getStandard());
        student.setSection(dto.getSection());
        student.setUser(user);

        Student updated = studentRepository.save(student);

        // 🔥 Publish UPDATED event
        eventProducer.publish(new StudentEvent("UPDATED", updated.getId(), updated.getRollNumber(), LocalDateTime.now()));

        return StudentMapper.toDTO(updated);
    }

   // @Override
    @CacheEvict(value = {"students","students_list"}, allEntries = true)
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Student not found");
        }
        studentRepository.deleteById(id);

        eventProducer.publish(new StudentEvent("DELETED", id, null, LocalDateTime.now()));
    }
}