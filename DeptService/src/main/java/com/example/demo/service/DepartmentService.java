package com.example.demo.service;

import com.example.demo.model.Department;
import com.example.demo.model.DeptEmps;


public interface DepartmentService {
	public String saveDepartment(Department department);
	public DeptEmps getDepartment(int depId);
	public Department getDepartmentForEmp(int deptId);

}
