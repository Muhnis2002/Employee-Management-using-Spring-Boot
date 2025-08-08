package com.example.demo.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.model.EmployeeDTO;

@FeignClient(name="EMPLOYEESERVICE",path="/emps")
public interface EmpClient {
	@GetMapping("/getEmpsByDeptId/{did}")
	public List<EmployeeDTO> getEmployeesByDeptId(@PathVariable("did") int did);

}
