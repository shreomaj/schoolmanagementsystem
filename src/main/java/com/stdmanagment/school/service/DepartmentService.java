package com.stdmanagment.school.service;

import java.util.List;

import com.stdmanagment.school.entity.Department;

public interface DepartmentService {
	
	Department createDept(Department dept);
	List<Department> getAll();
	Department getById(Long id);

}
