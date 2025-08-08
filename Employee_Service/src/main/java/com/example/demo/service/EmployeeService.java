package com.example.demo.service;

import java.util.List;

import com.example.demo.model.EmpDept;
import com.example.demo.model.Employee;

public interface EmployeeService {
	public String saveEmployee(Employee employee);
	public EmpDept getEmployee(int empId);
	public List<Employee> getEmployeesByDept(int deptId);

}
