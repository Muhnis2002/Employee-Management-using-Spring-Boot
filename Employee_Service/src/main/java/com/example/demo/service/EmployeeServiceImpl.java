package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.client.DeptClient;
import com.example.demo.model.Department;
import com.example.demo.model.EmpDept;
import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	@Autowired
	EmployeeRepository repo;

	@Autowired
	DeptClient deptClient;

	public String saveEmployee(Employee employee) {
		repo.save(employee);
		return "Employee Saved Successfully";
	}

	public EmpDept getEmployee(int empId) {
		Optional<Employee> optional = repo.findById(empId);
		Employee emp = optional.get();
		Department dept = deptClient.getDepartmentForEmp(emp.getDeptId());
		EmpDept empDept = new EmpDept();
		empDept.setEmp(emp);
		empDept.setDept(dept);
		return empDept;
	}

	@Override
	public List<Employee> getEmployeesByDept(int deptId) {
		return repo.findByDeptId(deptId);
	}

}
