package com.domain.example.domain_demo.service.impl;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.domain.example.domain_demo.model.Employee;
import com.domain.example.domain_demo.repository.DomainRepository;
import com.domain.example.domain_demo.service.DomainService;

@Service
public class DomainServiceImpl implements DomainService {

	@Autowired
	DomainRepository repo;
	
	/*
	 * @Autowired ExecutorService ex;
	 */
	
	/** This is to show how executorService will execute
	@Override
	public CompletableFuture<Employee> getEmployee(Integer empId) {
		ex.submit(() -> {
			return repo.getEmployee(empId);
		});
	}*/
	
	@Override
	@Async("taskExecutor")
	public CompletableFuture<Employee> getEmployee(Integer empId) {
		Employee emp = repo.getEmployee(empId);
		return CompletableFuture.completedFuture(emp);
	}

	@Override
	@Async("taskExecutor")
	public CompletableFuture<List<Employee>> getAllEmployees() {
		List<Employee> empList = repo.getAllEmployees();
		return CompletableFuture.completedFuture(empList);
	}

	@Override
	public void saveAllEmployees(List<Employee> list) {
		repo.saveAllEmployees(list);
	}

	@Override
	public Map<String, Long> getMaleAndFemaleCount() {
		Map<String, Long> maleAndFemaleCount = repo.getMaleAndFemaleCount();
		return maleAndFemaleCount;
	}

	@Override
	public void saveAllEmployees(Employee employee) {
		repo.saveEmployee(employee);
	}

}
