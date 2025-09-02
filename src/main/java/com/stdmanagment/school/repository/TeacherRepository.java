package com.stdmanagment.school.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stdmanagment.school.entity.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
	Optional<Teacher> findByEmployeeCode(String code);
	 boolean existsByEmployeeCode(String employeeCode);
}

