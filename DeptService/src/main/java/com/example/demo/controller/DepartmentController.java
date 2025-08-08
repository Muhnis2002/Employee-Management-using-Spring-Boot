package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Department;
import com.example.demo.model.DeptEmps;
import com.example.demo.service.DepartmentService;

@RestController
@RequestMapping("/dept")

public class DepartmentController {

	@Autowired
	DepartmentService service;

	@PostMapping("/save")  //http://localhost:8080/dept/save
	public String saveDepartment(@RequestBody Department dep) {
		return service.saveDepartment(dep);
	}

	@GetMapping("/getByDepId/{did}")  //http://localhost:8080/dept/getByDepId/1
	public DeptEmps getDepartment(@PathVariable("did") int depId) {
		return service.getDepartment(depId);
	}
	
	@GetMapping("/getByDeptForEmp/{id}")
	public Department getDepartmentForEmp(@PathVariable("id") int deptId)
	{
		return service.getDepartmentForEmp(deptId);
	}
	

}
