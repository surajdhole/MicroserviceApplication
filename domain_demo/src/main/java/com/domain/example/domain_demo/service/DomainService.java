package com.domain.example.domain_demo.service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

import com.domain.example.domain_demo.model.Employee;

public interface DomainService {
	
	public CompletableFuture<Employee> getEmployee(Integer empId);
	
	public CompletableFuture<List<Employee>> getAllEmployees();

	public void saveAllEmployees(List<Employee> list);

	public Map<String, Long> getMaleAndFemaleCount();

	public void saveAllEmployees(Employee employee);
}
