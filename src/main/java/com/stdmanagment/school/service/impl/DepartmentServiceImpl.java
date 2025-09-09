package com.stdmanagment.school.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.stdmanagment.school.entity.Department;
import com.stdmanagment.school.repository.DepartmentRepository;
import com.stdmanagment.school.service.DepartmentService;

import jakarta.transaction.Transactional;
@Service
@Transactional
public class DepartmentServiceImpl implements DepartmentService{
	@Autowired
	private DepartmentRepository deptRepo;

	
	@Override
	public List<Department> getAll() {
		// TODO Auto-generated method stub
		return deptRepo.findAll();
	}


	@Override
	public Department createDept(Department dept) {
		
		return deptRepo.save(dept);
	}


	public Department getById(Long id) {
		// TODO Auto-generated method stub
		return deptRepo.findById(id).orElse(null);
	}

}
