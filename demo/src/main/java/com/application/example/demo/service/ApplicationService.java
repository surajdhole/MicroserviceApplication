package com.application.example.demo.service;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;

import com.application.example.demo.entity.Employee;

public interface ApplicationService {
	
	public ResponseEntity<Employee> getEmployee(Integer empId);
	
	public List<Employee> getAllEmployee();

	public Map<String, Long> getMaleAndFemaleCount();

	public String saveEmployee(Employee employee);

}
