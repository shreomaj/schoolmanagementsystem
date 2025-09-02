package com.stdmanagment.school.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;

import org.springframework.stereotype.Service;

import com.stdmanagment.school.dto.TeacherDTO;
import com.stdmanagment.school.entity.Teacher;
import com.stdmanagment.school.entity.User;
import com.stdmanagment.school.event.TeacherEvent;
import com.stdmanagment.school.event.TeacherEventProducer;
import com.stdmanagment.school.mapper.TeacherMapper;
import com.stdmanagment.school.repository.TeacherRepository;
import com.stdmanagment.school.repository.UserRepository;
import com.stdmanagment.school.service.TeacherService;

@Service
public class TeacherServiceImpl implements TeacherService{
	@Autowired
	private TeacherRepository teacherRepo;
	@Autowired
	private UserRepository userRepo;
	@Autowired
	private  TeacherEventProducer eventProducer; 

	 @Override
	 @CacheEvict(value = {"teachers", "teachers_list"}, allEntries = true)
	 public TeacherDTO createTeacher(TeacherDTO dto) {
	        User user = userRepo.findById(dto.getUserId())
	                .orElseThrow(() -> new RuntimeException("User not found"));
	        Teacher entity = TeacherMapper.toEntity(dto, user);
	        Teacher saved = teacherRepo.save(entity);

	        // publish event
	        eventProducer.publish(new TeacherEvent("CREATED", saved.getId(), saved.getEmployeeCode(), LocalDateTime.now()));

	        return TeacherMapper.toDTO(saved);
	    }


	@Override
	@Cacheable(value = "teachers", key = "#id")
	public TeacherDTO getTeacherById(Long id) {
		return teacherRepo.findById(id)
				.map(TeacherMapper::toDTO)
				.orElseThrow(() -> new RuntimeException("Teacher not found"));
	}

	  @Override
	  @Cacheable(value = "teachers_list")
	  public List<TeacherDTO> getAllTeachers() {
	        return teacherRepo
	        		.findAll()
	        		.stream()
	        		.map(TeacherMapper::toDTO)
	        		.collect(Collectors.toList());
	}

	  @Override
	    @CacheEvict(value = {"teachers", "teachers_list"}, allEntries = true)
	    public TeacherDTO updateTeacher(Long id, TeacherDTO dto) {
	        Teacher existing = teacherRepo.findById(id)
	                .orElseThrow(() -> new RuntimeException("Teacher not found"));
	        existing.setFirstName(dto.getFirstName());
	        existing.setLastName(dto.getLastName());
	        existing.setEmployeeCode(dto.getEmployeeCode());
	        existing.setSubjectSpecialization(dto.getSubjectSpecialization());
	        Teacher updated = teacherRepo.save(existing);

	        eventProducer.publish(new TeacherEvent("UPDATED", updated.getId(), updated.getEmployeeCode(), LocalDateTime.now()));

	        return TeacherMapper.toDTO(updated);
	    }

	    @Override
	    @CacheEvict(value = {"teachers", "teachers_list"}, allEntries = true)
	    public void deleteTeacher(Long id) {
	    	if (!teacherRepo.existsById(id)) {
	            throw new RuntimeException("Teacher not found");
	        }
	        teacherRepo.deleteById(id);
	        eventProducer.publish(new TeacherEvent("DELETED", id, null, LocalDateTime.now()));
	    }
	

}
