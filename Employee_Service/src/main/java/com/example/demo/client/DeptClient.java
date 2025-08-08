package com.example.demo.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.model.Department;

@FeignClient(name = "DEPTSERVICE", path = "/dept")
public interface DeptClient {
	@GetMapping("/getByDeptForEmp/{did}")
	public Department getDepartmentForEmp(@PathVariable("did") int deptId);
}
