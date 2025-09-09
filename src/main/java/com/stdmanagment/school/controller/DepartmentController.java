package com.stdmanagment.school.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stdmanagment.school.entity.Department;
import com.stdmanagment.school.service.DepartmentService;

@RestController
@RequestMapping("/api/dept")
public class DepartmentController {
	@Autowired
	private DepartmentService deptService;
	
	@PostMapping("/create")
	public ResponseEntity<Department> createDept(@RequestBody Department dept){
		return  new ResponseEntity<>(deptService.createDept(dept), HttpStatus.CREATED);
	}
	@GetMapping
	public ResponseEntity<List<Department>> getAll(){
		return  new ResponseEntity<>(deptService.getAll(), HttpStatus.OK);
	}
	@GetMapping("/{id}")
	public ResponseEntity<Department> getByDepId(@PathVariable Long id){
		Department dept=deptService.getById(id);
		
		return  new ResponseEntity<>(dept, HttpStatus.OK);
	}
	
	
	

}
