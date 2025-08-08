package com.example.demo.model;

import jakarta.persistence.Table;
import lombok.Data;

@Table(name = "emp_info")
@Data

public class EmployeeDTO {
	
	private int empId;
	private String empName;
	private String empDesg;
	private int empSal;

}
