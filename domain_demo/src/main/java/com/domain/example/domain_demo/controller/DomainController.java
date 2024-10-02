package com.domain.example.domain_demo.controller;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.domain.example.domain_demo.model.Employee;
import com.domain.example.domain_demo.service.DomainService;

@RestController
@RequestMapping("/employee")
public class DomainController {
	
	@Autowired
	DomainService domainService;
	
	//@Async("taskExecutor")
	@GetMapping("/getEmployee/{id}")
	public Employee getMethodName(@PathVariable("id") Integer empId) throws InterruptedException, ExecutionException {
		CompletableFuture<Employee> emp = domainService.getEmployee(empId);
		return emp.get();
	}
	
	@GetMapping("/getAllEmployees")
	public ResponseEntity<List<Employee>> getAllEmployees() throws InterruptedException, ExecutionException {
		CompletableFuture<List<Employee>> empList = domainService.getAllEmployees();
		return new ResponseEntity<>(empList.get(), HttpStatus.OK);
	}
	
	
	@GetMapping("/getMaleAndFemaleCount")
	public ResponseEntity<Map<String, Long>> getMaleAndFemaleCount(){
		Map<String, Long> maleAndFemaleCount = domainService.getMaleAndFemaleCount();
		return new ResponseEntity<>(maleAndFemaleCount, HttpStatus.OK);
	}
	
	@PostMapping("/saveEmployee")
	public ResponseEntity<String> saveEmployee(@RequestBody Employee employee) {
		domainService.saveAllEmployees(employee);
		return new ResponseEntity<>("Employee Saved Successfully", HttpStatus.OK);
	}
}
