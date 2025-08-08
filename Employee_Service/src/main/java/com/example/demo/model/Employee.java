package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "emp_info")
@Data
@NoArgsConstructor
public class Employee {
	@Id
	private int empId;
	private String empName;
	private String empDesg;
	private int empSal;
	private int deptId;

}
