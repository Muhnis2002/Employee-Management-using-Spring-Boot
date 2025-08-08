package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.client.EmpClient;
import com.example.demo.model.Department;
import com.example.demo.model.DeptEmps;
import com.example.demo.model.EmployeeDTO;
import com.example.demo.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService {
	@Autowired
	DepartmentRepository repo;
	
	@Autowired
	EmpClient empClient;

	public String saveDepartment(Department dep) {
		repo.save(dep);
		return "Department Saved Successfully";
	}

	public DeptEmps getDepartment(int depId) {
		Optional<Department> optional = repo.findById(depId);
		Department dep=optional.get();
		List<EmployeeDTO> emps=empClient.getEmployeesByDeptId(depId);
		DeptEmps deptEmps=new DeptEmps();
		deptEmps.setDept(dep);
		deptEmps.setEmps(emps);
		return deptEmps;
	}

	@Override
	public Department getDepartmentForEmp(int deptId) {
		Department dep=repo.findByDeptId(deptId);
		return dep;
	}

}
