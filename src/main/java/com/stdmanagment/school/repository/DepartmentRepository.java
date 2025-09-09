package com.stdmanagment.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stdmanagment.school.entity.Department;

public interface DepartmentRepository  extends JpaRepository<Department, Long>{

}
