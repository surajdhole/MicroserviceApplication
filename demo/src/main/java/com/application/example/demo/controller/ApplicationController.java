package com.application.example.demo.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.application.example.demo.entity.Employee;
import com.application.example.demo.exception.EmployeeNotFoundException;
import com.application.example.demo.service.ApplicationService;
import com.application.example.demo.service.RabbitMQueueService;

@RestController
@RequestMapping("/application")
public class ApplicationController {
	
	@Autowired
	ApplicationService applicationService;
	
	@Autowired
	RabbitMQueueService rabbitMqService;
	
	//@GetMapping("/getApplication")
	@RequestMapping(path = "/getApplication", produces = "application/xml")
	public String getApplication(@RequestParam String str) {
		return "Hello " + str;
	}
	
	@GetMapping("/getEmployee")
	public ResponseEntity<Employee> getMethodName(@RequestParam Integer empId) {
		ResponseEntity<Employee> emp = applicationService.getEmployee(empId);
		
		if(emp.getBody() == null)
			throw new EmployeeNotFoundException("Employee is not present with given id:" + empId);
		return emp;
	}
	
	@PostMapping("/saveMessage")
	public ResponseEntity<String> saveMessage(@RequestBody String message) {
		rabbitMqService.sendMessage(message);
		return new ResponseEntity<>("Message saved successfully!!", HttpStatus.CREATED);
	}
	
	@PostMapping("/saveEmployees")
	public ResponseEntity<String> saveAllEmployees(@RequestBody List<Employee> empList) {
		rabbitMqService.saveAllEmployees(empList);
		return new ResponseEntity<>("Employees saved successfully!!", HttpStatus.CREATED);
	}
	
	@GetMapping("/getAllEmployees")
	public ResponseEntity<List<Employee>> getAllEmployees() {
		List<Employee> emp = applicationService.getAllEmployee();
		return new ResponseEntity<>(emp, HttpStatus.OK);
	}
	
	@GetMapping("/getMaleAndFemaleCount")
	public ResponseEntity<Map<String, Long>> getMaleAndFemaleCount() {
		Map<String, Long> maleAndFemaleCount = applicationService.getMaleAndFemaleCount();
		return new ResponseEntity<>(maleAndFemaleCount, HttpStatus.OK);
	}
	
	@PostMapping("/saveEmployee")
	public ResponseEntity<String> saveEmployee(@RequestBody Employee employee) {
		String msg = applicationService.saveEmployee(employee);
		return new ResponseEntity<>(msg, HttpStatus.OK);
	}
}
